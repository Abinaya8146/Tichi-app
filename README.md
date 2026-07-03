# Tichi Automation Testing Project

## Overview

This repository contains the manual and automation testing artifacts created for the Tichi application as part of a Quality Assurance (QA) testing project.

The project demonstrates fundamental software testing practices, including manual test case design and Selenium WebDriver automation for the application's login functionality.

## Project Objectives

- Perform manual testing of the application's login module.
- Design comprehensive positive and negative test cases.
- Automate the login functionality using Selenium WebDriver with Java.
- Maintain the project using Git and GitHub for version control.

## Project Structure

TichiAutomation/
│
├── README.md
├── pom.xml
├── testng.xml
└── src
    └── test
        └── java
            └── LoginTest.java

Repository Root
│
├── Tichi-app-QaTestcases.xlsx
└── TichiAutomation/

## Technologies Used

- Java
- Selenium WebDriver
- Maven
- TestNG
- Git
- GitHub
- Microsoft Excel

## Manual Testing

The manual testing document includes test cases covering:

- Valid Login
- Invalid Email
- Invalid Password
- Empty Email Field
- Empty Password Field
- Empty Login Form
- Invalid Email Format
- Password Validation
- Error Message Verification
- UI Validation
- Boundary Value Testing
- Negative Testing
- Positive Testing

The complete manual test cases are available in:

**Tichi-app-QaTestcases.xlsx**

## Automation Testing

The Selenium automation script performs the following actions:

- Launches the browser
- Opens the login page
- Enters email credentials
- Enters password
- Clicks the Login button
- Verifies successful execution
- Closes the browser

## Automation Test Scenario

### Login Test

**Precondition**

- Browser is installed.
- Selenium dependencies are configured.

**Test Steps**

1. Launch Chrome Browser
2. Navigate to the Login Page
3. Enter Email
4. Enter Password
5. Click Login
6. Verify Login
7. Close Browser

## Tools & Frameworks

| Tool | Purpose |
|-------|---------|
| Java | Programming Language |
| Selenium WebDriver | Browser Automation |
| Maven | Dependency Management |
| TestNG | Test Execution |
| Git | Version Control |
| GitHub | Repository Hosting |
| Excel | Manual Test Documentation |

## Repository Contents

- Manual QA Test Cases
- Selenium Login Automation
- Maven Configuration
- TestNG Configuration
- Project Documentation

## Future Enhancements

The project can be extended by adding:

- Page Object Model (POM)
- Data-Driven Testing using Excel
- Cross Browser Testing
- Screenshot Capture on Failure
- Extent Reports
- Continuous Integration (GitHub Actions/Jenkins)
- Parallel Test Execution

## Author

**Abinayasri Gunasekaran**

Bachelor of Technology (Information Technology)

Software Testing | Manual Testing | Selenium Automation | Java | SQL | Git | GitHub

## Version

Version: 1.0

## License

This project is created for educational and internship demonstration purposes.
