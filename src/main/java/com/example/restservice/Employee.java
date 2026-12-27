package com.example.restservice;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"employee_id", "first_name", "last_name", "email", "title"})
public class Employee {
    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String title;

    @JsonCreator
    public Employee(
            @JsonProperty("employee_id") String employeeId,
            @JsonProperty("first_name") String firstName,
            @JsonProperty("last_name") String lastName,
            @JsonProperty("email") String email,
            @JsonProperty("title") String title) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.title = title;
    }

    @JsonProperty("employee_id")
    public String getEmployeeId() { return employeeId; }

    @JsonProperty("first_name")
    public String getFirstName() { return firstName; }

    @JsonProperty("last_name")
    public String getLastName() { return lastName; }

    public String getEmail() { return email; }

    public String getTitle() { return title; }

    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public void setFirstName(String firstName) { this.firstName = firstName; }

    public void setLastName(String lastName) { this.lastName = lastName; }

    public void setEmail(String email) { this.email = email; }

    public void setTitle(String title) { this.title = title; }
}
