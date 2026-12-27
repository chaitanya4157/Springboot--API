# Employee Management REST API using Java Spring Boot

A small REST service that lists and adds employees using JSON. Built for a software engineering job simulation.

## Tech stack
Java 17, Spring Boot, Gradle, JUnit, Mockito

## Endpoints
| Method | URL | Description |
|---|---|---|
| GET | `/employees` | Returns all employees |
| POST | `/employees` | Adds an employee (returns `201 Created`) |

## Run
    ./gradlew bootRun

On Windows use `gradlew.bat bootRun`.

## Demo
With the application running, in a second terminal:

    bash demo.sh

## Test
    ./gradlew test

## Limitations
Data is kept in memory and resets on restart. There is no input validation or duplicate-ID check.

## Credits
Project setup is based on the Spring guide [Building a RESTful Web Service](https://github.com/spring-guides/gs-rest-service).
