# Contacts

**A practical demonstration of the differences between a _monolithic_ approach to business modeling and a layered architecture.**

## Goal

To provide a practical demonstration of the ideas discussed in my upcoming [blog post](https://medium.com/@willchinelato).

## Introduction

This project features a single business model: `Contact`. While a real-world Calendar application would involve multiple related models, this project uses just one to simplify the comparison between architectural patterns.

## Monolith

In the `monolith` package, you will find classes that follow a monolithic approach to data modeling. To set them apart, all classes in this package use the `Mono` suffix. Here, the `Contact` class is acting simultaneously as the Business Model, the Persistence Entity, and the Data Transfer Object (DTO).

## Layered

In the `layered` package, responsibilities are explicitly decoupled. Each class has a single purpose:
* `Contact`: The pure business/domain model.
* `ContactEntity`: The persistence entity.
* `ContactResponse`: The Data Transfer Object (DTO) used for API responses.

## Running

This project uses Java 21 (Liberica-21.0.10) and Spring Boot 4.0.2 (Framework, Data and WebMVC). 

All classes are fully covered by unit and integration tests. This project uses [Testcontainers](https://testcontainers.com/modules/postgresql/), so ensure that Docker is running and accessible by the user executing the tests.

To run the tests:

```bash
./gradlew test
```

Test and coverage reports will be available in the `${project.rootDir}/build/reports/` directory.
