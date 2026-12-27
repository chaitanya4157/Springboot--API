package com.example.restservice;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeManager employeeManager;

    @Test
    void getReturnsEmployeeList() throws Exception {
        Employees employees = new Employees();
        employees.setEmployeeList(List.of(
                new Employee("1", "Asha", "Rao", "asha.rao@example.com", "Software Engineer")));
        when(employeeManager.getEmployees()).thenReturn(employees);

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Employees.length()").value(1))
                .andExpect(jsonPath("$.Employees[0].first_name").value("Asha"));
    }

    @Test
    void postAddsEmployee() throws Exception {
        String json = """
                {"employee_id":"4","first_name":"Dana","last_name":"Kim",
                 "email":"dana.kim@example.com","title":"Designer"}
                """;

        mockMvc.perform(post("/employees").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.employee_id").value("4"));

        verify(employeeManager).addEmployee(argThat(e -> "Dana".equals(e.getFirstName())));
    }

    @Test
    void postRejectsMalformedJson() throws Exception {
        mockMvc.perform(post("/employees").contentType(MediaType.APPLICATION_JSON).content("{bad"))
                .andExpect(status().isBadRequest());
    }
}
