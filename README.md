# 🧪 Hybrid Automation Framework

[![CI Status](https://img.shields.io/badge/CI-Passing-brightgreen?style=for-the-badge)](https://github.com/your-org/your-repo/actions)
[![API Tests](https://img.shields.io/badge/API%20Tests-Automated-blue?style=for-the-badge)](https://github.com/your-org/your-repo/actions)
[![Scheduled Tests](https://img.shields.io/badge/Scheduled%20Tests-Enabled-purple?style=for-the-badge)](https://github.com/your-org/your-repo/actions)
[![Deploy Reports](https://img.shields.io/badge/Reports-GitHub%20Pages-orange?style=for-the-badge)](https://github.com/your-org/your-repo/actions)

A production-ready **hybrid test automation framework** for **Web**, **API**, and **Mobile** validation using **Java 11**, **Maven**, **Cucumber BDD**, **Serenity BDD**, **Allure Reports**, **Selenium WebDriver**, **Rest Assured**, and **Appium**.

This framework is designed to support scalable functional automation with reusable components, centralized configuration, rich reporting, and CI/CD integration.

---

## 🚀 Quick Start

Get the framework running in a few minutes:

```bash
# 1) Clone the repository
git clone https://github.com/your-org/your-repo.git

# 2) Navigate to the project
cd hybrid-automation-framework

# 3) Run all configured tests and generate Serenity report
mvn clean verify

# 4) Run only web tests
mvn clean verify -Dtest=WebRunner

# 5) Run only API tests
mvn clean verify -Dtest=APIRunner

# 6) Run only mobile tests
mvn clean verify -Dtest=MobileRunner
```

Open the Serenity report after execution:

```bash
start target/site/serenity/index.html
```

Serve the Allure report if Allure CLI is installed:

```bash
allure serve target/allure-results
```

---

## 📚 Table of Contents

- [✨ Features](#-features)
- [🧰 Technology Stack](#-technology-stack)
- [🖼️ Architecture Snapshot](#️-architecture-snapshot)
- [📁 Project Structure](#-project-structure)
- [💻 System Requirements](#-system-requirements)
- [✅ Prerequisites](#-prerequisites)
- [⚙️ Setup and Installation](#️-setup-and-installation)
- [🔐 Configuration Guide](#-configuration-guide)
- [▶️ Running Tests](#️-running-tests)
  - [Web Tests](#web-tests)
  - [API Tests](#api-tests)
  - [Mobile Tests](#mobile-tests)
  - [Tag-Based Execution](#tag-based-execution)
- [📊 Viewing Reports](#-viewing-reports)
- [🔁 CI/CD Integration](#-cicd-integration)
- [🛠️ Troubleshooting](#️-troubleshooting)
- [🤝 Contributing](#-contributing)
- [📄 License](#-license)
- [📬 Contact / Support](#-contact--support)

---

## ✨ Features

- 🌐 **Web automation** with Selenium WebDriver
- 🔌 **API automation** with Rest Assured
- 📱 **Mobile automation** with Appium
- 🥒 **BDD implementation** using Cucumber feature files
- 📈 **Dual reporting** with Serenity and Allure
- 🧩 **Modular framework design** for Web, API, and Mobile layers
- ⚙️ **Centralized configuration** via `config.properties`
- 🪝 **Shared hooks** for setup and teardown
- 🧪 **Tag-based execution** for smoke, regression, platform-specific runs
- 📦 **Maven-based build and execution**
- 🔄 **CI/CD ready** with GitHub Actions workflow support
- 📸 **Screenshot capture on failures**
- 🧾 **Test data support** using JSON files
- 🧠 **Reusable utility classes** for dates, strings, and test data operations

---

## 🧰 Technology Stack

| Category | Tools / Libraries |
|---|---|
| Language | Java 11 |
| Build Tool | Maven |
| BDD | Cucumber 7 |
| Web Testing | Selenium 4 |
| API Testing | Rest Assured 5 |
| Mobile Testing | Appium Java Client 9 |
| Reporting | Serenity BDD, Allure |
| Test Runner | JUnit / CucumberWithSerenity |
| Assertions | AssertJ, TestNG |
| Driver Management | WebDriverManager |
| JSON Handling | Jackson |
| Logging | SLF4J |

---

## 🖼️ Architecture Snapshot

```text
                    ┌─────────────────────────────┐
                    │   Feature Files (BDD)       │
                    │ Web / API / Mobile          │
                    └──────────────┬──────────────┘
                                   │
                         ┌─────────▼─────────┐
                         │  Runner Classes    │
                         │ Web/API/Mobile     │
                         └─────────┬─────────┘
                                   │
                    ┌──────────────┼──────────────┐
                    │              │              │
             ┌──────▼──────┐ ┌────▼─────┐ ┌──────▼──────┐
             │ UI Steps     │ │ API Steps │ │ Mobile Steps │
             └──────┬──────┘ └────┬─────┘ └──────┬──────┘
                    │             │              │
             ┌──────▼──────┐ ┌────▼─────┐ ┌──────▼──────┐
             │ Page Objects │ │ Requests │ │ Mobile Pages │
             └──────┬──────┘ └────┬─────┘ └──────┬──────┘
                    │             │              │
             ┌──────▼─────────────────────────────────────┐
             │ Config / Hooks / Utilities / Test Data     │
             └────────────────────────────────────────────┘
                                   │
                          ┌────────▼────────┐
                          │ Reports / CI/CD │
                          │ Serenity/Allure │
                          └─────────────────┘
```

---

## 📁 Project Structure

```text
hybrid-automation-framework/
├── .github/
│   └── workflows/
│       └── deploy-reports.yml
├── pom.xml
├── REPORTING.md
├── src/
│   └── test/
│       ├── java/
│       │   ├── api/
│       │   │   ├── requests/
│       │   │   │   ├── BaseAPIClient.java
│       │   │   │   └── UserAPIRequest.java
│       │   │   ├── runners/
│       │   │   │   └── APIRunner.java
│       │   │   └── stepdefinitions/
│       │   │       └── UserAPIStepDefinitions.java
│       │   ├── config/
│       │   │   ├── ConfigReader.java
│       │   │   ├── DriverFactory.java
│       │   │   └── MobileDriverFactory.java
│       │   ├── hooks/
│       │   │   └── Hooks.java
│       │   ├── mobile/
│       │   │   ├── pages/
│       │   │   │   ├── BaseMobilePage.java
│       │   │   │   └── MobileLoginPage.java
│       │   │   ├── runners/
│       │   │   │   └── MobileRunner.java
│       │   │   └── stepdefinitions/
│       │   │       └── MobileLoginStepDefinitions.java
│       │   ├── ui/
│       │   │   ├── pages/
│       │   │   │   ├── BasePage.java
│       │   │   │   └── LoginPage.java
│       │   │   ├── runners/
│       │   │   │   └── WebRunner.java
│       │   │   └── stepdefinitions/
│       │   │       └── LoginStepDefinitions.java
│       │   └── utils/
│       │       ├── DateTimeUtils.java
│       │       ├── StringUtils.java
│       │       └── TestDataReader.java
│       └── resources/
│           ├── allure.properties
│           ├── categories.json
│           ├── config.properties
│           ├── serenity.properties
│           ├── features/
│           │   ├── api/
│           │   │   └── UserAPI.feature
│           │   ├── mobile/
│           │   │   └── MobileLogin.feature
│           │   └── ui/
│           │       └── Login.feature
│           └── testdata/
│               └── users.json
├── README.md
├── CONTRIBUTING.md
├── CHANGELOG.md
├── LICENSE
└── .gitignore
```

---

## 💻 System Requirements

Minimum recommended setup:

- **OS:** Windows 10/11, macOS, or Linux
- **Java:** JDK 11
- **Maven:** 3.8+
- **Git:** Latest stable version
- **Browser:** Chrome / Firefox / Edge for web testing
- **Node.js:** Required only if installing Allure via npm
- **Appium Server:** Required for mobile testing
- **Android Studio / Xcode:** Required for local mobile device/emulator setup
- **Internet Access:** Required for sample public endpoints used by default configuration

---

## ✅ Prerequisites

Before running tests, ensure the following are installed and configured:

### General
- Java 11
- Maven
- Git

### Web Automation
- Chrome / Firefox / Edge installed
- Compatible browser drivers are handled automatically by WebDriverManager

### API Automation
- Network access to the configured API endpoint:
  - `https://jsonplaceholder.typicode.com`

### Mobile Automation
- Appium server running
- Android emulator / physical device or iOS simulator / device available
- Mobile capabilities configured in `src/test/resources/config.properties`

### Reporting
- Allure CLI optional but recommended for local Allure report visualization

Useful links:
- [Java Downloads](https://adoptium.net/)
- [Apache Maven](https://maven.apache.org/download.cgi)
- [Appium](https://appium.io/docs/en/latest/)
- [Allure Documentation](https://docs.qameta.io/allure/)
- [Serenity BDD Documentation](https://serenity-bdd.github.io/docs/guide/user_guide_intro)

---

## ⚙️ Setup and Installation

### 1. Clone the repository

```bash
git clone https://github.com/your-org/your-repo.git
cd hybrid-automation-framework
```

### 2. Verify Java and Maven

```bash
java -version
mvn -version
```

### 3. Download project dependencies

```bash
mvn clean install -DskipTests
```

### 4. Optional: Install Allure CLI

#### Windows
```bash
scoop install allure
```

#### npm
```bash
npm install -g allure-commandline --save-dev
```

#### macOS
```bash
brew install allure
```

### 5. Update runtime configuration

Edit:

```text
src/test/resources/config.properties
```

Update values such as:
- `browser`
- `headless`
- `baseUrl`
- `apiBaseUrl`
- `appium.server.url`
- `mobile.platform`
- `mobile.deviceName`
- `mobile.platformVersion`
- `mobile.appPath`

---

## 🔐 Configuration Guide

The primary configuration file is:

```text
src/test/resources/config.properties
```

### Key configuration areas

#### Web
```properties
browser=chrome
headless=false
timeout=30
baseUrl=https://the-internet.herokuapp.com
```

#### API
```properties
apiBaseUrl=https://jsonplaceholder.typicode.com
api.timeout=30
api.retry.attempts=3
```

#### Mobile
```properties
appium.server.url=http://localhost:4723
mobile.platform=Android
mobile.deviceName=emulator-5554
mobile.platformVersion=11.0
mobile.appPackage=com.example.app
mobile.appActivity=.MainActivity
mobile.bundleId=com.example.app
mobile.appPath=
```

#### Reporting
```properties
screenshot.onFailure=true
screenshot.directory=target/screenshots
report.directory=target/cucumber-reports
report.format=html,json
log.file.path=target/logs/automation.log
```

### Example: headless web execution

```bash
mvn clean verify -Dtest=WebRunner -Dheadless=true
```

### Example: run on a different browser

```bash
mvn clean verify -Dtest=WebRunner -Dbrowser=firefox
```

### Example: mobile execution with runtime parameters

```bash
mvn clean verify -Dtest=MobileRunner -Dplatform=android -DdeviceName="Pixel 5" -DplatformVersion="13.0" -DappPath="C:/apps/demo.apk"
```

---

## ▶️ Running Tests

The framework uses runner classes for each channel:

- `ui.runners.WebRunner`
- `api.runners.APIRunner`
- `mobile.runners.MobileRunner`

### Web Tests

Run all web scenarios:

```bash
mvn clean verify -Dtest=WebRunner
```

Run smoke web tests:

```bash
mvn clean verify -Dtest=WebRunner -Dcucumber.filter.tags="@smoke and @web"
```

Run web tests in headless mode:

```bash
mvn clean verify -Dtest=WebRunner -Dheadless=true -Dbrowser=chrome
```

### API Tests

Run all API scenarios:

```bash
mvn clean verify -Dtest=APIRunner
```

Run regression API tests:

```bash
mvn clean verify -Dtest=APIRunner -Dcucumber.filter.tags="@regression and @api"
```

Run a quick API smoke suite:

```bash
mvn clean verify -Dtest=APIRunner -Dcucumber.filter.tags="@smoke or @api"
```

### Mobile Tests

Run all mobile scenarios:

```bash
mvn clean verify -Dtest=MobileRunner
```

Run Android mobile tests:

```bash
mvn clean verify -Dtest=MobileRunner -Dcucumber.filter.tags="@android and @mobile"
```

Run iOS mobile tests:

```bash
mvn clean verify -Dtest=MobileRunner -Dcucumber.filter.tags="@ios and @mobile"
```

Run mobile tests with explicit device details:

```bash
mvn clean verify -Dtest=MobileRunner -Dplatform=android -DdeviceName="emulator-5554" -DplatformVersion="11.0" -DappPath="C:/path/to/app.apk"
```

### Tag-Based Execution

Examples:

```bash
# Smoke tests
mvn clean verify -Dcucumber.filter.tags="@smoke"

# Regression tests
mvn clean verify -Dcucumber.filter.tags="@regression"

# Ignore skipped scenarios
mvn clean verify -Dcucumber.filter.tags="not @ignore"

# Combined execution
mvn clean verify -Dcucumber.filter.tags="@api or @web"
```

### Example feature coverage

The sample API suite validates scenarios such as:

- Get user details by ID
- Get all users
- Get user posts
- Create a new user
- Update user details
- Delete a user
- Validate not found behavior

---

## 📊 Viewing Reports

The framework supports both **Serenity BDD** and **Allure** reports.

### Serenity Report

Generated during:

```bash
mvn clean verify
```

Location:

```text
target/site/serenity/index.html
```

Open on Windows:

```bash
start target/site/serenity/index.html
```

### Allure Report

Generate results by running tests:

```bash
mvn clean test
```

Serve Allure locally:

```bash
allure serve target/allure-results
```

Generate static Allure report:

```bash
allure generate target/allure-results --clean -o target/allure-report
allure open target/allure-report
```

### Report output locations

| Report Type | Location |
|---|---|
| Serenity report | `target/site/serenity/` |
| Allure results | `target/allure-results/` |
| Allure report | `target/allure-report/` |
| Cucumber HTML/JSON/XML | `target/cucumber-reports/` |
| Screenshots | `target/screenshots/` |
| Logs | `target/logs/` |

### Detailed reporting guide

For an in-depth reporting walkthrough, see:

➡️ [`REPORTING.md`](./REPORTING.md)

---

## 🔁 CI/CD Integration

The framework includes GitHub Actions support for report deployment via:

```text
.github/workflows/deploy-reports.yml
```

### What the workflow does

- Triggers after the CI workflow completes successfully
- Downloads Allure results artifacts
- Generates Allure reports
- Preserves report history
- Pushes reports to the `gh-pages` branch
- Publishes reports through GitHub Pages

### CI/CD highlights

- ✅ GitHub Pages deployment for Allure reports
- ✅ Historical report support
- ✅ Manual workflow dispatch supported
- ✅ Artifact upload for deployed reports
- ✅ JDK 11 setup for consistency with the framework

### Typical CI command

```bash
mvn clean verify
```

### Example pipeline-friendly commands

```bash
# Run all tests in CI
mvn clean verify

# Run API tests only
mvn clean verify -Dtest=APIRunner

# Run a smoke suite
mvn clean verify -Dcucumber.filter.tags="@smoke"

# Generate Allure static report
allure generate target/allure-results --clean -o target/allure-report
```

### Badge placeholders

Replace these placeholder URLs in the badges at the top of this file with your real repository links.

---

## 🛠️ Troubleshooting

### 1. Maven build fails immediately
**Possible causes**
- Java version mismatch
- Maven not installed correctly
- Dependency download/network issue

**Check**
```bash
java -version
mvn -version
mvn -U clean verify
```

### 2. Web tests do not launch the browser
**Possible causes**
- Invalid browser value in `config.properties`
- Browser not installed
- Environment restrictions in CI

**Check**
```properties
browser=chrome
headless=false
```

Try:

```bash
mvn clean verify -Dtest=WebRunner -Dbrowser=chrome -Dheadless=true
```

### 3. API tests fail due to endpoint issues
**Possible causes**
- API base URL not reachable
- Corporate proxy/network restrictions
- Test data or endpoint mismatch

**Check**
```properties
apiBaseUrl=https://jsonplaceholder.typicode.com
```

### 4. Mobile tests fail to start
**Possible causes**
- Appium server is not running
- Device/emulator not connected
- App path or capabilities are incorrect

**Check**
```bash
appium
adb devices
```

Verify mobile properties:
```properties
appium.server.url=http://localhost:4723
mobile.platform=Android
mobile.deviceName=emulator-5554
mobile.platformVersion=11.0
```

### 5. Serenity report not generated
Use:

```bash
mvn clean verify
```

Then verify:

```text
target/site/serenity/index.html
```

### 6. Allure command not found
Install Allure CLI:

```bash
npm install -g allure-commandline --save-dev
```

Or on Windows:

```bash
scoop install allure
```

### 7. Reports show stale data
Always clean before execution:

```bash
mvn clean verify
```

### 8. Screenshots are missing
Verify these settings:

```properties
screenshot.onFailure=true
screenshot.directory=target/screenshots
serenity.take.screenshots=FOR_FAILURES
```

### 9. Tag filtering does not work as expected
Confirm the exact tag names in feature files and use quotes when needed:

```bash
mvn clean verify -Dcucumber.filter.tags="@smoke and not @ignore"
```

---

## 🤝 Contributing

Contributions are welcome. Please read:

➡️ [`CONTRIBUTING.md`](./CONTRIBUTING.md)

Recommended flow:

1. Fork the repository
2. Create a feature branch
3. Add or update tests
4. Run the impacted suites locally
5. Update documentation where needed
6. Open a pull request

---

## 📄 License

This project is licensed under the **MIT License**.

See:

➡️ [`LICENSE`](./LICENSE)

---

## 📬 Contact / Support

For help, issues, or enhancements:

- Create an issue in your repository issue tracker
- Review [`REPORTING.md`](./REPORTING.md) for report-specific guidance
- Review [`CONTRIBUTING.md`](./CONTRIBUTING.md) before submitting changes
- Consult official docs:
  - [Serenity BDD](https://serenity-bdd.github.io/docs/guide/user_guide_intro)
  - [Allure](https://docs.qameta.io/allure/)
  - [Cucumber](https://cucumber.io/docs/cucumber/)
  - [Selenium](https://www.selenium.dev/documentation/)
  - [Rest Assured](https://rest-assured.io/)
  - [Appium](https://appium.io/docs/en/latest/)

---

## 🌟 Framework Highlights

- One framework for **Web + API + Mobile**
- Clean Maven execution model
- Beginner-friendly BDD structure
- Rich reports for both technical and business stakeholders
- Ready for local execution and CI/CD pipelines
- Extensible design for future integrations and test suites

Happy testing! 🚀