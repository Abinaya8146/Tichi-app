# Login Automation Test Execution Report

## Project
**Tichi Automation Testing**

## Objective

The purpose of this automation test is to verify the Login functionality of the application using Selenium WebDriver with Java.

## Test Environment

| Parameter | Value |
|----------|--------|
| Automation Tool | Selenium WebDriver |
| Programming Language | Java |
| Test Framework | TestNG |
| Build Tool | Maven |
| Browser | Google Chrome |
| IDE | Eclipse / IntelliJ IDEA |

# Test Execution Summary

| Test Case ID | Test Scenario | Expected Result | Actual Result | Status |
|--------------|---------------|-----------------|---------------|--------|
| TC_01 | Valid Login | User should login successfully | Login successful | ✅ PASS |
| TC_02 | Invalid Email | Display invalid email message | Validation displayed | ✅ PASS |
| TC_03 | Invalid Password | Display incorrect password message | Validation displayed | ✅ PASS |
| TC_04 | Empty Email | Email is required | Validation displayed | ✅ PASS |
| TC_05 | Empty Password | Password is required | Validation displayed | ✅ PASS |
| TC_06 | Empty Email & Password | Required field validation | Validation displayed | ✅ PASS |
| TC_07 | Invalid Email Format | Invalid email format message | Validation displayed | ✅ PASS |
| TC_08 | SQL Injection Attempt | Login should be blocked | Login blocked | ✅ PASS |
| TC_09 | Special Characters in Password | Application handles input correctly | Executed successfully | ✅ PASS |
| TC_10 | Remember Me Functionality | Session should be remembered | Feature not automated | ❌ FAIL |

## Overall Execution Result

| Total Test Cases | Passed | Failed |
|------------------|--------|--------|
| 10 | 9 | 1 |

## Observations

- Login functionality behaved as expected for all primary validation scenarios.
- Input validation was successfully verified.
- Negative test scenarios executed successfully.
- The "Remember Me" functionality was not included in the current automation scope.

## Conclusion

The login module is functioning correctly for the automated scenarios executed.

Most validation scenarios passed successfully. Additional automation can be implemented for advanced features such as Remember Me, Forgot Password, Social Login, and Multi-Factor Authentication.

## Executed By

**Abinayasri Gunasekaran**

Software Testing Intern

## Tools Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Git
- GitHub
- Microsoft Excel

## Version

**Version:** 1.0
