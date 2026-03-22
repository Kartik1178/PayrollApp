# Employee Payroll App - BridgeLabz Spring Boot Assignment

A Spring Boot REST API for the Employee Payroll Application.

## Author
Kartikeya

## Use Cases
| Branch | Description | HTTP Method | Endpoint |
|--------|-------------|-------------|----------|
| UC1-employee-payroll-setup | Spring Boot project setup with all dependencies | - | - |
| UC2-rest-controller | REST Controller with GET, POST, PUT, DELETE endpoints | ALL | `/employeepayrollservice` |

## Dependencies
- Spring Web
- Spring Boot DevTools
- Spring Data JPA
- MySQL Driver
- Validation

## Run
mvn spring-boot:run

## CURL Commands
curl localhost:8080/employeepayrollservice/ -w "\n"
curl localhost:8080/employeepayrollservice/get/1 -w "\n"
curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"Lisa\",\"salary\":2000}" "http://localhost:8080/employeepayrollservice/create" -w "\n"
curl -X PUT -H "Content-Type: application/json" -d "{\"name\":\"Lisa\",\"salary\":2000}" "http://localhost:8080/employeepayrollservice/update/1" -w "\n"
curl -X DELETE localhost:8080/employeepayrollservice/delete/1 -w "\n"
