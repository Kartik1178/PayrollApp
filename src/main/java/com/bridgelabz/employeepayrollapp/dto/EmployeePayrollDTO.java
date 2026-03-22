package com.bridgelabz.employeepayrollapp.dto;

/*
 * EmployeePayrollDTO.java
 *
 * Data Transfer Object for the Employee Payroll Application.
 * Carries employee data (name and salary) between the REST Controller
 * and the service/repository layers. Used in POST and PUT requests
 * where the client sends JSON body that Spring deserializes using Jackson.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeePayrollDTO {

    // Name of the employee - must not be blank
    @NotBlank(message = "Employee name cannot be blank")
    public String name;

    // Salary of the employee - must be a positive value of at least 1
    @NotNull(message = "Employee salary cannot be null")
    @Min(value = 1, message = "Salary must be at least 1")
    public double salary;

    // Default no-args constructor required by Jackson for JSON deserialization
    public EmployeePayrollDTO() {
    }

    // Parameterised constructor to create a DTO with name and salary
    public EmployeePayrollDTO(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}
