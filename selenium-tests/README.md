# Maven Selenium Suite

Standalone Selenium/JUnit 5 smoke tests for a configurable web application.

## Requirements

- Java 17
- Maven 3.9+
- Google Chrome

## Run locally

```powershell
cd selenium-tests
$env:SELENIUM_BASE_URL="https://example.com"
mvn test
```

Alternatively, pass the URL directly:

```powershell
mvn test -Dselenium.baseUrl=https://example.com
```
