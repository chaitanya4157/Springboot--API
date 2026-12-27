package com.example.restservice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EmployeeManagerTest {

    @Test
    void startsWithThreeEmployees() {
        assertEquals(3, new EmployeeManager().getEmployees().getEmployeeList().size());
    }

    @Test
    void addEmployeeAppendsToList() {
        EmployeeManager manager = new EmployeeManager();
        Employee dana = new Employee("4", "Dana", "Kim", "dana.kim@example.com", "Designer");

        manager.addEmployee(dana);

        assertEquals(4, manager.getEmployees().getEmployeeList().size());
        assertEquals(dana, manager.getEmployees().getEmployeeList().get(3));
    }
}
