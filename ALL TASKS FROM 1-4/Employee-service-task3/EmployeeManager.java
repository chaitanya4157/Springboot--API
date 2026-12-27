package com.example.restservice;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class EmployeeManager {
    private final Employees employees = new Employees();

    public EmployeeManager() {
        employees.setEmployeeList(new ArrayList<>(List.of(
            new Employee("1", "Asha", "Rao", "asha.rao@example.com", "Software Engineer"),
            new Employee("2", "Ben", "Carter", "ben.carter@example.com", "Product Manager"),
            new Employee("3", "Chen", "Li", "chen.li@example.com", "QA Engineer")
        )));
    }

    public void addEmployee(Employee employee) { employees.addEmployee(employee); }

    public Employees getEmployees() { return employees; }
}
