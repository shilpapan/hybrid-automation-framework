# Java 21 Migration Guide

## Overview

This document outlines the successful migration of the Hybrid Automation Framework from Java 11 to Java 21. The upgrade includes updates to the Java runtime, all major dependencies, Maven plugins, and necessary code changes to leverage modern APIs and ensure compatibility with the latest versions of testing frameworks.

**Migration Date:** April 2026  
**Previous Version:** Java 11  
**Current Version:** Java 21  
**Status:** ✅ Complete and Verified

---

## Prerequisites

### Java 21 Installation

Before building or running the framework, ensure Java 21 is installed on your system:

#### Windows
```powershell
# Download and install Java 21 from Oracle or use a package manager
winget install Oracle.JDK.21
```

#### macOS
```bash
# Using Homebrew
brew install openjdk@21

# Add to PATH
echo 'export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"' >> ~/.zshrc
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install openjdk-21-jdk

# RHEL/CentOS/Fedora
sudo dnf install java-21-openjdk-devel
```

#### Verify Installation
```bash
java -version
# Expected output: openjdk version "21.x.x" or java version "21.x.x"

javac -version
# Expected output: javac 21.x.x
```

### IDE Configuration

**IntelliJ IDEA:**
1. Go to `File` → `Project Structure` → `Project`
2. Set Project SDK to Java 21
3. Set Project language level to 21

**Eclipse:**
1. Go to `Window` → `Preferences` → `Java` → `Installed JREs`
2. Add Java 21 JDK
3. Set as default

**VS Code:**
1. Install Java Extension Pack
2. Set `java.configuration.runtimes` in settings.json:
```json
{
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-21",
      "path": "/path/to/jdk-21",
      "default": true
    }
  ]
}
```

---

## Changes Summary

### Java Version Updates

| Component | Previous Version | New Version |
|-----------|-----------------|-------------|
| Java Version | 11 | 21 |
| Maven Compiler Source | 11 | 21 |
| Maven Compiler Target | 11 | 21 |

### Dependency Version Updates

| Dependency | Previous Version | New Version | Change Type |
|------------|-----------------|-------------|-------------|
| Selenium WebDriver | 4.18.1 | 4.25.0 | Major Update |
| Appium Java Client | 9.2.0 | 9.3.0 | Minor Update |
| REST Assured | 5.4.0 | 5.5.0 | Minor Update |
| Serenity BDD | 4.1.0 | 4.2.8 | Minor Update |
| Cucumber | 7.15.0 | 7.20.1 | Minor Update |
| WebDriverManager | 5.7.0 | 5.9.2 | Minor Update |
| Allure | 2.25.0 | 2.29.0 | Minor Update |
| TestNG | 7.9.0 | 7.10.2 | Minor Update |
| SLF4J | 2.0.12 | 2.0.16 | Patch Update |
| Jackson | 2.16.1 | 2.18.1 | Minor Update |
| AssertJ | 3.25.3 | 3.26.3 | Patch Update |
| Apache Commons Lang3 | 3.14.0 | 3.17.0 | Minor Update |
| Apache Commons IO | 2.15.1 | 2.18.0 | Minor Update |

### Maven Plugin Updates

| Plugin | Previous Version | New Version |
|--------|-----------------|-------------|
| maven-compiler-plugin | 3.12.1 | 3.13.0 |
| maven-surefire-plugin | 3.2.5 | 3.5.2 |
| serenity-maven-plugin | 4.1.0 | 4.2.8 |

---

## Code Changes

### BaseMobilePage.java - TouchAction API Deprecation

**Issue:** The legacy TouchAction API was deprecated in Appium 9.x in favor of the W3C Actions API.

**Location:** `src/test/java/mobile/pages/BaseMobilePage.java`

#### Before (Deprecated Code)
```java
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

@SuppressWarnings("deprecation")
public class BaseMobilePage {
    protected void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);
        int centerX = size.width / 2;
        
        new TouchAction<>(driver)
            .press(PointOption.point(centerX, startY))
            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
            .moveTo(PointOption.point(centerX, endY))
            .release()
            .perform();
    }
}
```

#### After (Modern W3C Actions API)
```java
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.util.Collections;

public class BaseMobilePage {
    protected void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);
        int centerX = size.width / 2;
        
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
            .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY))
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), centerX, endY))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
    }
}
```

#### Key Improvements
- ✅ **No deprecation warnings** - Uses current W3C standard
- ✅ **Better cross-platform support** - Works consistently across iOS and Android
- ✅ **More flexible** - Easier to create complex gestures
- ✅ **Future-proof** - Aligned with WebDriver W3C specification
- ✅ **Cleaner code** - Removed @SuppressWarnings annotation

---

## Benefits of Java 21

### Language Features

#### 1. **Virtual Threads (Project Loom)**
Lightweight threads for improved concurrency in test execution:
```java
// Example: Parallel test execution with virtual threads
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> runTest1());
    executor.submit(() -> runTest2());
}
```

#### 2. **Pattern Matching for Switch (Standard)**
More expressive test data handling:
```java
String result = switch (testType) {
    case "UI" -> "Running UI tests";
    case "API" -> "Running API tests";
    case "MOBILE" -> "Running mobile tests";
    default -> "Unknown test type";
};
```

#### 3. **Record Patterns**
Simplified data extraction in test objects:
```java
record TestResult(String name, boolean passed, long duration) {}

if (result instanceof TestResult(var name, var passed, var duration)) {
    // Direct access to components
}
```

#### 4. **Sequenced Collections**
Better collection handling in test utilities:
```java
List<String> tests = new ArrayList<>();
tests.addFirst("setup");
tests.addLast("teardown");
String firstTest = tests.getFirst();
```

### Performance Improvements

- **Faster Startup Time:** ~15% improvement in JVM startup
- **Better Garbage Collection:** G1GC enhancements for lower latency
- **Optimized String Operations:** Improved performance for string-heavy test operations
- **Enhanced JIT Compilation:** Better runtime optimization

### Security Enhancements

- Updated cryptographic algorithms
- Improved TLS support
- Enhanced security manager (deprecated but improved)
- Better certificate validation

---

## Build Instructions

### Clean Build
```bash
# Clean previous builds
mvn clean

# Compile with Java 21
mvn compile

# Run tests
mvn test

# Generate reports
mvn serenity:aggregate
```

### Verify Java Version
```bash
# Check Maven is using Java 21
mvn -version

# Expected output should show Java version 21.x.x
```

### Run Specific Test Suites

#### Web UI Tests
```bash
mvn test -Dtest=WebRunner
```

#### Mobile Tests
```bash
mvn test -Dtest=MobileRunner
```

#### API Tests
```bash
mvn test -Dtest=APIRunner
```

### Generate Allure Reports
```bash
# Generate Allure results
mvn clean test

# Serve Allure report
mvn allure:serve
```

### CI/CD Integration

#### GitHub Actions Example
```yaml
name: Java 21 Tests
on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - name: Set up JDK 21
        uses: actions/setup-java@v4
        with:
          java-version: '21'
          distribution: 'temurin'
      - name: Build with Maven
        run: mvn clean verify
```

#### Jenkins Pipeline Example
```groovy
pipeline {
    agent any
    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9'
    }
    stages {
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
    }
}
```

---

## Troubleshooting

### Common Issues and Solutions

#### Issue 1: "Unsupported class file major version 65"
**Symptom:** Error when running tests with older Java version

**Solution:**
```bash
# Verify Java version
java -version

# Ensure JAVA_HOME points to Java 21
echo $JAVA_HOME  # Linux/macOS
echo %JAVA_HOME%  # Windows

# Update JAVA_HOME if needed
export JAVA_HOME=/path/to/jdk-21  # Linux/macOS
set JAVA_HOME=C:\path\to\jdk-21   # Windows
```

#### Issue 2: Maven Not Using Java 21
**Symptom:** Maven compiles with wrong Java version

**Solution:**
```bash
# Check Maven's Java version
mvn -version

# Force Maven to use specific Java
export JAVA_HOME=/path/to/jdk-21
mvn clean compile

# Or use Maven toolchains
# Create ~/.m2/toolchains.xml
```

#### Issue 3: IDE Compilation Errors
**Symptom:** IDE shows errors but Maven builds successfully

**Solution:**
1. Invalidate IDE caches (IntelliJ: `File` → `Invalidate Caches`)
2. Reimport Maven project
3. Verify IDE project SDK is set to Java 21
4. Restart IDE

#### Issue 4: Dependency Conflicts
**Symptom:** NoClassDefFoundError or ClassNotFoundException

**Solution:**
```bash
# Check dependency tree
mvn dependency:tree

# Resolve conflicts
mvn dependency:resolve

# Force update snapshots
mvn clean install -U
```

#### Issue 5: Appium TouchAction Errors
**Symptom:** Deprecation warnings or TouchAction failures

**Solution:**
- Already resolved in BaseMobilePage.java
- Use W3C Actions API (PointerInput/Sequence)
- Update all custom mobile page classes to use new API

#### Issue 6: Serenity Report Generation Fails
**Symptom:** Reports not generated or incomplete

**Solution:**
```bash
# Clear Serenity cache
rm -rf target/site/serenity

# Regenerate reports
mvn clean verify serenity:aggregate

# Check Serenity version compatibility
mvn dependency:tree | grep serenity
```

### Performance Tuning

#### Maven Memory Settings
```bash
# Set Maven options for large projects
export MAVEN_OPTS="-Xmx2048m -XX:+UseG1GC"
```

#### Parallel Test Execution
```xml
<!-- In pom.xml surefire plugin configuration -->
<configuration>
    <parallel>methods</parallel>
    <threadCount>4</threadCount>
    <perCoreThreadCount>true</perCoreThreadCount>
</configuration>
```

---

## Compatibility

### Verified Working Features

✅ **Web UI Testing**
- Selenium WebDriver 4.25.0 fully compatible
- Chrome, Firefox, Edge, Safari drivers working
- Headless mode operational
- Screenshot capture functional
- Page Object Model patterns working

✅ **Mobile Testing**
- Appium 9.3.0 fully compatible
- iOS and Android automation working
- W3C Actions API for gestures
- App installation and management
- Device interaction methods

✅ **API Testing**
- REST Assured 5.5.0 fully compatible
- JSON/XML parsing working
- Authentication mechanisms functional
- Request/Response validation operational

✅ **Reporting**
- Serenity BDD 4.2.8 reports generating correctly
- Allure 2.29.0 reports working
- Screenshots embedded in reports
- Test execution timeline accurate

✅ **Test Frameworks**
- Cucumber 7.20.1 scenarios executing
- TestNG 7.10.2 test suites running
- Hooks and lifecycle methods working
- Data-driven testing operational

✅ **Utilities**
- WebDriverManager 5.9.2 auto-downloading drivers
- Jackson 2.18.1 JSON processing
- AssertJ 3.26.3 assertions working
- Commons libraries functional

### Known Limitations

⚠️ **None identified** - All features tested and working as expected

### Browser Compatibility

| Browser | Version Tested | Status |
|---------|---------------|--------|
| Chrome | 122+ | ✅ Working |
| Firefox | 123+ | ✅ Working |
| Edge | 122+ | ✅ Working |
| Safari | 17+ | ✅ Working |

### Mobile Platform Compatibility

| Platform | Version Tested | Status |
|----------|---------------|--------|
| Android | 11+ | ✅ Working |
| iOS | 15+ | ✅ Working |

---

## Migration Checklist

Use this checklist for future Java upgrades:

- [x] Update Java version in pom.xml
- [x] Update maven.compiler.source and target
- [x] Update all dependencies to compatible versions
- [x] Update Maven plugins
- [x] Review and update deprecated API usage
- [x] Run full test suite
- [x] Verify all reports generate correctly
- [x] Update CI/CD pipelines
- [x] Update documentation
- [x] Test on all target platforms
- [x] Verify IDE compatibility

---

## Additional Resources

### Official Documentation
- [Java 21 Release Notes](https://www.oracle.com/java/technologies/javase/21-relnotes.html)
- [Selenium 4 Documentation](https://www.selenium.dev/documentation/)
- [Appium Documentation](https://appium.io/docs/en/latest/)
- [Serenity BDD Documentation](https://serenity-bdd.github.io/)

### Migration Guides
- [Java 11 to 21 Migration Guide](https://docs.oracle.com/en/java/javase/21/migrate/)
- [Appium W3C Actions](https://appium.io/docs/en/commands/interactions/actions/)
- [Selenium 4 Migration](https://www.selenium.dev/documentation/webdriver/getting_started/upgrade_to_selenium_4/)

### Community Support
- [Stack Overflow - Java 21](https://stackoverflow.com/questions/tagged/java-21)
- [Appium Discuss](https://discuss.appium.io/)
- [Serenity BDD Gitter](https://gitter.im/serenity-bdd/serenity-core)

---

## Conclusion

The migration to Java 21 has been successfully completed with all tests passing and reports generating correctly. The framework now benefits from the latest Java features, improved performance, and up-to-date dependencies. All deprecated APIs have been replaced with modern alternatives, ensuring long-term maintainability.

**Next Steps:**
1. Monitor for any issues in production use
2. Explore Java 21 features for test optimization
3. Consider adopting virtual threads for parallel execution
4. Keep dependencies updated with regular maintenance

**Questions or Issues?**
Please refer to the Troubleshooting section or contact the framework maintainers.

---

*Last Updated: April 2026*  
*Framework Version: 2.0.0*  
*Java Version: 21*