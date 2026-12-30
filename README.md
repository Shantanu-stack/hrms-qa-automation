# HRMS QA Automation Framework

An end-to-end QA automation framework for the OrangeHRM demo application using Selenium WebDriver, Java, TestNG, Maven, REST Assured, SQL/JDBC validation, Page Object Model, and ExtentReports.

## Project Highlights

- Page Object Model based Selenium framework
- Valid and invalid login automation
- Employee creation workflow
- REST API GET and POST validation
- HTTP status-code and JSON response validation
- SQL/JDBC employee record validation
- Explicit waits for dynamic web elements
- External configuration through properties
- Thread-safe WebDriver management
- TestNG XML suite execution
- Headless execution for CI environments
- ExtentReports with failure screenshot support
- GitHub Actions CI workflow

## Test Coverage

| Area | Scenarios |
|---|---|
| UI Automation | Valid login, invalid login, employee creation |
| API Automation | GET user details, POST user details |
| Database Validation | Employee record lookup using SQL/JDBC |
| Reporting | ExtentReports and failure screenshots |
| CI Execution | GitHub Actions with Maven and headless Chrome |

## Technology Stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- REST Assured
- H2 Database
- JDBC
- ExtentReports
- WebDriverManager
- Git and GitHub
- GitHub Actions

![Build Status](https://github.com/Shantanu-stack/hrms-qa-automation/actions/workflows/ci.yml/badge.svg)
## Project Structure

```text
hrms-qa-automation
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
│   └── test
│       └── java
├── testng.xml
├── pom.xml
└── .github
    └── workflows
        └── ci.yml



