# Password Validation – Java Basics Project

## Overview

A Java console application that validates password strength based on predefined security requirements.

The project was developed as part of my Java learning journey, focusing on Java fundamentals, methods, conditional logic, collections, and object-oriented programming (OOP).

The application is designed to evolve into a continuously running password validation tool with interactive user input and a dedicated exit command.

## Current Features

The application currently implements the following validation rules:

- **Minimum length:** Password must contain at least 8 characters.
- **Digit requirement:** Password must contain at least one numeric digit (0–9).
- **Uppercase and lowercase:** Password must contain at least one uppercase and one lowercase letter.
- **Common password detection:** Checks passwords against a predefined collection of commonly used passwords.
- **Validation messages:** Collects validation errors and displays feedback to the user.

## Technologies & Tools

- Java 25
- Apache Maven
- JUnit 5
- Java Collections (Set)
- StringBuilder
- Scanner
- IntelliJ IDEA

## Project Structure

```text
PasswordValidationJavaBasicsProject/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── Main.java
│   │   │       └── PasswordValidator.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│           └── org/example/
│               └── PasswordValidatorTest.java
│
├── pom.xml
└── README.md
```

## How to Run

### Prerequisites

- Java JDK 25 or compatible version.
- Apache Maven.
- Git.

### Clone the repository

```bash
git clone https://github.com/alexcarasiov/PasswordValidationJavaBasicsProject.git
```

### Run the application

Navigate to the project directory and execute:

```bash
mvn compile
```

Run the `Main.java` class from your IDE.

## Validation Examples

| Requirement | Example | Expected result |
|---|---|---|
| Minimum length | `Abc123` | Invalid |
| Contains a digit | `Password` | Invalid |
| Uppercase and lowercase | `PASSWORD123` | Invalid |
| Meets basic requirements | `Password123` | Valid, if not common |
| Common password | `Password123` | Invalid if included in the common password list |

## Testing

JUnit is included as the testing framework.

The project contains a dedicated `PasswordValidatorTest` class for unit testing individual validation methods.

Planned test coverage includes:
- Minimum password length.
- Digit validation.
- Uppercase and lowercase validation.
- Common password detection.
- Special character validation.
- Overall password validation.

## Roadmap

The project will be continuously improved as new Java concepts and programming techniques are learned.

- [x] Basic project structure using Maven.
- [x] Separate password validation logic from the Main class.
- [x] Minimum password length validation.
- [x] Digit validation.
- [x] Uppercase and lowercase validation.
- [x] Common password collection using Set.
- [x] Centralized validation messages using StringBuilder.
- [ ] Complete special character validation.
- [ ] Implement and complete JUnit unit tests.
- [ ] Add continuous application execution using a loop.
- [ ] Implement an exit command (e.g. `exit`) to terminate the application.
- [ ] Improve input handling and error management.
- [ ] Load common passwords from an external file.
- [ ] Refactor and improve code structure.

## Learning Objectives

This project provides practical experience with:

- Java fundamentals and syntax.
- Methods, parameters, and return values.
- Conditional statements and loops.
- String manipulation.
- Java Collections Framework.
- Static methods and variables.
- Encapsulation and OOP principles.
- Unit testing with JUnit.
- Maven project management.

---

**Status:** Work in Progress

This repository is actively maintained and will be updated as I progress through my Java development training.