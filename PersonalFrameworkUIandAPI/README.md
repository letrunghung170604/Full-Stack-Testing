# PersonalFrameworkUIandAPI

A unified automation framework for **UI** and **API** testing, built to support maintainable test development, independent execution, data-driven validation, cross-browser coverage, and failure-focused evidence collection.

---

## Table of Contents

- [Overview](#overview)
- [Key Highlights](#key-highlights)
- [Technology Stack](#technology-stack)
- [Framework Design Principles](#framework-design-principles)
- [Project Structure](#project-structure)
- [Component Responsibilities](#component-responsibilities)
- [Test Coverage](#test-coverage)
- [Test Data Management](#test-data-management)
- [Logging and Failure Evidence](#logging-and-failure-evidence)
- [Execution](#execution)
- [Execution Outputs](#execution-outputs)
- [Getting Started](#getting-started)
- [Notes for Contributors](#notes-for-contributors)

---

## Overview

`PersonalFrameworkUIandAPI` is a Java automation framework that combines:

- **UI automation** using Selenium WebDriver
- **API automation** using Rest Assured
- **BDD execution** using Cucumber
- **Suite orchestration** using TestNG
- **Data-driven testing** using Excel
- **Structured logging** using Log4j2
- **Failure evidence collection** using screenshots and video recording

The framework is separated into a reusable framework core and project-specific test assets, making it easier to maintain, scale, and onboard new contributors.

---

## Key Highlights

| Feature | Description |
|---|---|
| Unified UI and API framework | Supports both frontend and backend automation in one repository |
| Independent test execution | Test cases are designed to run independently without relying on execution order |
| Parallel execution | Framework structure supports parallel execution for faster regression cycles |
| Cross-browser support | UI execution supports **Chrome** and **Firefox** |
| Excel-driven testing | Test inputs are externalized in Excel for maintainability and reuse |
| Failure screenshots | UI failures generate screenshot evidence automatically |
| Failure video recording | UI failures also generate video evidence for investigation |
| Log4j2 logging | Execution logging is centralized and structured for troubleshooting |
| BDD + direct execution | Supports both **Cucumber Step Definition flow** and **direct TestNG class execution** |
| Organized framework layers | Shared framework utilities are separated from business test assets |
| API schema assets | API validation is supported by dedicated schema resources |
| Suite-based execution | Test execution is grouped through `All.xml`, `API.xml`, and `UI.xml` |

---

## Technology Stack

| Category | Tool / Library |
|---|---|
| Language | Java |
| Build Tool | Maven |
| UI Automation | Selenium WebDriver |
| API Automation | Rest Assured |
| BDD | Cucumber |
| Test Runner | TestNG |
| Logging | Log4j2 |
| Test Data | Excel / Apache POI |
| Reporting Support | Allure integration and execution artifacts |
| Evidence Capture | Screenshot utility and video recording helper |

---

## Framework Design Principles

The framework is organized around a few core design goals:

- **Reusability**: common setup, hooks, helpers, keywords, and listeners are placed in a shared framework layer.
- **Separation of concerns**: framework infrastructure is separated from project-specific pages, features, and test cases.
- **Execution flexibility**: the same project supports BDD execution through Cucumber and direct execution through TestNG test classes.
- **Maintainability**: test data, schemas, configs, suites, and logs are externalized and clearly organized.
- **Failure diagnosis**: logs, screenshots, and video evidence are available to support debugging.

---

## Project Structure

```text
PersonalFrameworkUIandAPI
├── .idea
├── ExportData
│   ├── Images
│   └── Videos
├── logs
│   └── logfile.log
├── reports
│   └── allure-report
├── src
│   ├── main
│   │   ├── java
│   │   │   └── DoPrepare
│   │   │       ├── Commons
│   │   │       │   ├── BaseTest
│   │   │       │   ├── SetUp
│   │   │       │   └── UiRunContext
│   │   │       ├── Extensions
│   │   │       │   └── JUnitTestListenerExtension
│   │   │       ├── Globals
│   │   │       │   ├── ConfigsGlobal
│   │   │       │   ├── EndPointGlobal
│   │   │       │   ├── SpecBuilder
│   │   │       │   └── TokenGlobal
│   │   │       ├── Helpers
│   │   │       │   ├── CaptureHelp
│   │   │       │   ├── CSVHelper
│   │   │       │   ├── ExcelHelp
│   │   │       │   ├── JsonHelper
│   │   │       │   ├── PropertiesHelper
│   │   │       │   ├── RecordHelp
│   │   │       │   └── SystemHelper
│   │   │       ├── Hooks
│   │   │       │   ├── CucumberHook
│   │   │       │   └── ScenarioContext
│   │   │       ├── Keywords
│   │   │       │   ├── ApiKeywords
│   │   │       │   └── UiKeywords
│   │   │       ├── Listeners
│   │   │       │   ├── CucumberListener
│   │   │       │   └── TestListener
│   │   │       ├── Reports
│   │   │       │   └── AllureManager
│   │   │       └── Utils
│   │   │           └── LogUtils
│   │   └── resources
│   │       └── log4j2.properties
│   └── test
│       ├── java
│       │   └── DoProject
│       │       ├── Cucumber
│       │       │   ├── Features
│       │       │   │   ├── API
│       │       │   │   │   ├── LoginAPI.feature
│       │       │   │   │   └── ProductAPI.feature
│       │       │   │   └── UI
│       │       │   │       ├── LoginUI.feature
│       │       │   │       ├── LogoutUI.feature
│       │       │   │       └── PaymentUI.feature
│       │       │   ├── Runners
│       │       │   │   ├── API
│       │       │   │   │   ├── LoginAPI
│       │       │   │   │   └── ProductAPI
│       │       │   │   └── UI
│       │       │   │       ├── LoginUI
│       │       │   │       ├── LogoutUI
│       │       │   │       └── PaymentUI
│       │       │   └── StepDefinitions
│       │       │       ├── API
│       │       │       │   ├── LoginAPI
│       │       │       │   └── ProductAPI
│       │       │       └── UI
│       │       │           ├── LoginUI
│       │       │           ├── LogoutUI
│       │       │           └── PaymentUI
│       │       ├── Models_BUILDER
│       │       │   ├── LoginAPI
│       │       │   └── ProductAPI
│       │       ├── Models_POJO
│       │       │   ├── LoginAPI
│       │       │   └── ProductAPI
│       │       ├── Pages
│       │       │   ├── Login
│       │       │   ├── Logout
│       │       │   └── Payment
│       │       └── TestCases
│       │           ├── API
│       │           │   ├── LoginAPI
│       │           │   └── ProductAPI
│       │           └── UI
│       │               ├── LoginUI
│       │               ├── LogoutUI
│       │               └── PaymentUI
│       └── resources
│           ├── Configs
│           │   └── Config.properties
│           ├── Schemas
│           │   ├── ProductAPI_TC1
│           │   ├── ProductAPI_TC2
│           │   ├── ProductAPI_TC3
│           │   └── ProductAPI_TC4
│           ├── Suites
│           │   ├── All.xml
│           │   ├── API.xml
│           │   └── UI.xml
│           └── TestData
│               └── DataUI.xlsx
├── target
├── .gitignore
├── pom.xml
└── README.md
```

---

## Component Responsibilities

### 1. `DoPrepare`
Shared framework layer that contains reusable technical components.

| Package | Responsibility |
|---|---|
| `Commons` | Driver setup, shared runtime context, and base framework initialization |
| `Extensions` | Testing extensions used by the framework |
| `Globals` | Centralized API configuration, endpoints, specs, and token-related objects |
| `Helpers` | Utility classes for screenshot capture, Excel reading, JSON/CSV handling, properties, video recording, and system operations |
| `Hooks` | Cucumber lifecycle hooks and scenario-level shared state |
| `Keywords` | Reusable wrappers for UI and API interactions |
| `Listeners` | Test and Cucumber listeners for execution tracking and logging |
| `Reports` | Reporting utility support such as Allure integration |
| `Utils` | Common utility classes such as custom logging helpers |

### 2. `DoProject`
Project-specific automation layer that contains actual test assets.

| Package | Responsibility |
|---|---|
| `Cucumber/Features` | Business-readable BDD scenarios for UI and API |
| `Cucumber/Runners` | Cucumber entry points for grouped execution |
| `Cucumber/StepDefinitions` | Mapping layer between Gherkin steps and automation code |
| `Models_BUILDER` | Builder-style objects for API request construction |
| `Models_POJO` | Structured POJO classes for API payloads and responses |
| `Pages` | Reusable UI page/business flow implementations |
| `TestCases` | Direct TestNG-based automation classes for API and UI |

### 3. `src/test/resources`
Externalized runtime assets and execution support files.

| Resource Area | Responsibility |
|---|---|
| `Configs` | Framework configuration properties |
| `Schemas` | API schema validation files |
| `Suites` | TestNG suite files for execution grouping |
| `TestData` | Excel-based input data for test cases |

---

## Test Coverage

The current framework structure includes the following coverage areas.

| Layer | Covered Areas |
|---|---|
| UI | Login, Logout, Payment |
| API | Login, Product |

This enables end-to-end validation across both user-facing workflows and backend service behavior within a single project.

---

## Test Data Management

The framework uses **Excel-based test data** stored under:

```text
src/test/resources/TestData/DataUI.xlsx
```

### Benefits of the current approach

- test data is separated from automation logic
- scenario inputs are easier to maintain
- datasets can be reused across multiple negative and positive cases
- business values are easier to review without modifying code

Based on the current class structure, the data is organized per functional area, for example:

- `LoginData`
- `LogoutData`
- `PaymentData`

---

## Logging and Failure Evidence

### Logging

The framework uses **Log4j2** for structured runtime logging.

| Item | Location |
|---|---|
| Log configuration | `src/main/resources/log4j2.properties` |
| Runtime log file | `logs/logfile.log` |

### Failure Evidence

The framework is designed to generate UI failure evidence automatically.

| Evidence Type | Location |
|---|---|
| Screenshots | `ExportData/Images` |
| Videos | `ExportData/Videos` |

This helps investigation by preserving the visible state of the application at the moment of failure.

---

## Execution

The framework is executed through TestNG suite XML files located under:

```text
src/test/resources/Suites/
```

### Available Suites

| Suite | Purpose |
|---|---|
| `All.xml` | Runs the full scope of automation |
| `API.xml` | Runs API coverage only |
| `UI.xml` | Runs UI coverage only |

### Execution from IDE

Run one of the following suite files directly from the IDE:

- `src/test/resources/Suites/All.xml`
- `src/test/resources/Suites/API.xml`
- `src/test/resources/Suites/UI.xml`

### Execution from Maven

```bash
mvn clean test -DsuiteXmlFile=src/test/resources/Suites/API.xml
mvn clean test -DsuiteXmlFile=src/test/resources/Suites/UI.xml
mvn clean test -DsuiteXmlFile=src/test/resources/Suites/All.xml
```

### Browser Scope

UI execution supports:

- Chrome
- Firefox

---

## Execution Outputs

After execution, the main framework outputs can be found in the following locations:

| Output | Location |
|---|---|
| Screenshots | `ExportData/Images` |
| Videos | `ExportData/Videos` |
| Logs | `logs/logfile.log` |
| Allure-related output | `reports/allure-report` |
| Build output | `target` |

---

## Getting Started

### Prerequisites

Before running the project, make sure the following are available in the local environment:

- Java
- Maven
- Chrome browser
- Firefox browser
- Access to project dependencies defined in `pom.xml`

### Recommended First Read for New Contributors

A new contributor can understand the framework faster by reviewing the project in this order:

1. `pom.xml`
2. `src/main/java/DoPrepare`
3. `src/test/resources/Configs/Config.properties`
4. `src/test/resources/TestData/DataUI.xlsx`
5. `src/test/java/DoProject/Pages`
6. `src/test/java/DoProject/TestCases`
7. `src/test/java/DoProject/Cucumber`
8. `src/test/resources/Suites`

---

## Notes for Contributors

### Execution Style

This project supports two styles of automation execution:

| Style | Description |
|---|---|
| Cucumber-based | Feature files are mapped through runners and step definitions |
| Class-based | Test cases can also be executed directly through TestNG classes |

### Design Characteristics

The current implementation shows several strong maintainability characteristics:

- framework utilities are centralized in a reusable shared layer
- business test assets are grouped cleanly under `DoProject`
- page objects are separated from suite and runner logic
- hooks and listeners are organized for lifecycle handling and execution visibility
- schemas, configs, suites, logs, and test data are all externalized
- UI and API automation coexist without being mixed into a single unclear structure

### Suitable Use Cases

This framework is suitable for:

- smoke testing
- functional regression testing
- UI validation across supported browsers
- API contract and response validation
- mixed UI/API execution within the same test repository

