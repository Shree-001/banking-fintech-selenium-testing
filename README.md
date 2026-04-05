# Banking FinTech QA Automation Framework

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.9.0-orange.svg)
![RestAssured](https://img.shields.io/badge/RestAssured-5.4.0-yellow.svg)
![Maven](https://img.shields.io/badge/Maven-3.8+-red.svg)
![Allure](https://img.shields.io/badge/Allure-Reports-brightgreen.svg)

UI + API test automation for banking application.

## Table of Contents
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Folder Structure](#folder-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Test Coverage](#test-coverage)
- [Configuration](#configuration)
- [License](#license)

## Tech Stack
| Technology | Version | Description |
|---|---|---|
| Java | 11 | Programming Language |
| Selenium | 4.18.1 | Browser Automation |
| TestNG | 7.9.0 | Testing Framework |
| RestAssured | 5.4.0 | API Testing |
| Maven | 3.8+ | Build Tool |
| WebDriverManager | 5.8.0 | Driver Management |
| Apache POI | 5.2.5 | Excel Data-Driven Testing |
| ExtentReports | 5.1.1 | Secondary Reporting |

## Architecture
```text
Tests → UI Layer (Selenium POM) → Way2Automation Banking Demo
Tests → API Layer (RestAssured) → Restful-Booker API
```

## Folder Structure
```text
banking-fintech-selenium-testing/
│
├── src/
│   ├── main/java/com/banking/
│   │   ├── api/
│   │   ├── base/
│   │   ├── config/
│   │   ├── pages/
│   │   └── utils/
│   │
│   └── test/java/com/banking/tests/
│       ├── api/
│       ├── ui/
│       └── resources/
│
├── screenshots/
├── reports/
├── logs/
├── pom.xml
├── testng.xml
├── testng-api.xml
├── .gitignore
└── README.md
```

## Prerequisites
- Java 11 or higher
- Maven 3.8 or higher
- Chrome Browser

## Setup Instructions
1. Clone the repository
   ```bash
   git clone https://github.com/Shree-001/banking-fintech-selenium-testing.git
   ```
2. Create `config.properties` in `src/test/resources/`.
3. Run all tests: 
   ```bash
   mvn clean test
   ```
4. Run only API tests:
   ```bash
   mvn test -Dgroups=api
   ```
5. Run only UI tests:
   ```bash
   mvn test -Dgroups=smoke
   ```
6. View Allure report:
   ```bash
   allure serve target/allure-results
   ```

## Test Coverage
| Module | Test Class | Tests | Type |
|--------|-----------|-------|------|
| Login | LoginTest | 5 | UI |
| Dashboard | DashboardTest | 4 | UI |
| Fund Transfer | TransferTest | 4 | UI |
| Account Statement | AccountStatementTest | 4 | UI |
| Bill Payment | BillPaymentTest | 3 | UI |
| Authentication | AuthApiTest | 4 | API |
| Booking CRUD | BookingApiTest | 8 | API |
| End to End | EndToEndTest | 2 | E2E |

## Configuration
Create `src/test/resources/config.properties` from this template:
```properties
base.url=https://www.way2automation.com/demo-site.html
browser=chrome
implicit.wait=15
explicit.wait=20
headless=false

api.base.url=https://restful-booker.herokuapp.com
api.username=***
api.password=***
api.timeout=15

ui.username=***
ui.password=***
```

## License
MIT License
