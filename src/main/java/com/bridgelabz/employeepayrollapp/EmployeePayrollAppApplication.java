package com.bridgelabz.employeepayrollapp;

/*
 * EmployeePayrollAppApplication.java
 *
 * Main entry point for the Employee Payroll Spring Boot Application.
 * This application serves as the backend for the Employee Payroll UI,
 * replacing the JSONServer with a full Spring Boot REST API.
 * It supports all CRUD operations - GET, POST, PUT and DELETE
 * on the employee payroll data stored in MySQL database.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeePayrollAppApplication {

    // Launches the embedded Tomcat server and starts the Spring application context
    public static void main(String[] args) {
        SpringApplication.run(EmployeePayrollAppApplication.class, args);
    }
}
