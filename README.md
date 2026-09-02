# OpenCart Automation Testing Project

## Project Overview

This project is a Selenium WebDriver automation testing framework developed
to automate functional test scenarios for the OpenCart demo application.

The framework follows the Page Object Model (POM) design pattern and uses
TestNG for test execution and assertions.

## Application Under Test

OpenCart Demo

URL: https://tutorialsninja.com/demo/

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- PageFactory
- Apache POI
- Log4j2
- Extent Reports
- Git
- GitHub

## Testing Covered

- Account Registration
- Login
- Data-Driven Login Testing
- Product Search
- Add Product to Cart
- Product/Cart Functional Testing

## Framework Structure

src/test/java
├── PageObjects
│   ├── BasePage
│   ├── HomePage
│   ├── AccountRegister
│   ├── LoginPage
│   ├── MyAccountPage
│   └── SearchPage
│
├── TestBase
│   └── BaseClass
│
├── TestCase
│   ├── TC01AccountRegister
│   ├── TC02LoginPageTest
│   ├── TC01LoginDataDrivenTest
│   └── TC03SearchProduct
│
└── Utilities
    ├── DataProviders
    ├── ExcelUtility
    └── ExtentReportManager

## Key Features

- Page Object Model using PageFactory
- Explicit Waits for synchronization
- Data-driven testing using Excel
- TestNG assertions
- TestNG groups and suite execution
- Log4j2 logging
- Extent HTML reporting
- Screenshot capture on test failure
- Local browser execution
- Remote Selenium Grid configuration

## Test Data

Login test data is maintained in an Excel file using Apache POI.

## Reporting

Extent Reports are generated after test execution and provide:

- Test execution status
- Test name
- Test groups
- Failure details
- Screenshots for failed tests

## Execution

The test suite can be executed using the TestNG XML files provided in the project.

Example:
Master.xml

The browser and execution environment can be configured through:
src/test/resources/config.properties

## CI/CD and Containerization

- Docker: Familiar with Selenium Grid container setup and execution workflow.
- Jenkins: Familiar with CI/CD pipeline configuration for automated test execution.
- 
## Author

Bhavitha
