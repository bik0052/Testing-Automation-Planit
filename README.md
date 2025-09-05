# Planit Automation Assessment

## Overview
This project automates 3 Planit technical assessment test cases using:
- Selenium WebDriver
- TestNG
- ExtentReports (`TestReport.html`)
- Maven (Java 17)
- GitHub Actions & Jenkins

## How to Run

### Local
```bash
mvn clean test
```
Reports generated at `target/TestReport.html`.

### GitHub Actions
Workflow defined in `.github/workflows/maven.yml`.

### Jenkins
Pipeline defined in `Jenkinsfile`.
