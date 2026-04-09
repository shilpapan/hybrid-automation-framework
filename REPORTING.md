# Test Reporting Guide

## Table of Contents
- [Overview](#overview)
- [Serenity BDD Reports](#serenity-bdd-reports)
- [Allure Reports](#allure-reports)
- [Report Comparison](#report-comparison)
- [CI/CD Integration](#cicd-integration)
- [Troubleshooting](#troubleshooting)
- [Best Practices](#best-practices)

---

## Overview

The Hybrid Automation Framework supports two powerful reporting frameworks:

1. **Serenity BDD** - Comprehensive BDD-style reports with living documentation
2. **Allure Reports** - Modern, interactive test reports with rich visualizations

Both reporting tools are pre-configured and ready to use. You can generate either or both reports based on your needs.

### Key Features

| Feature | Serenity BDD | Allure Reports |
|---------|--------------|----------------|
| BDD Support | ✅ Excellent | ✅ Good |
| Screenshots | ✅ Automatic | ✅ Automatic |
| Test History | ✅ Yes | ✅ Yes |
| Trends | ✅ Yes | ✅ Yes |
| Categories | ✅ Yes | ✅ Yes |
| Requirements Traceability | ✅ Excellent | ⚠️ Limited |
| Interactive UI | ⚠️ Basic | ✅ Excellent |
| CI/CD Integration | ✅ Easy | ✅ Easy |

---

## Serenity BDD Reports

### Overview

Serenity BDD provides comprehensive test reports with:
- Living documentation from feature files
- Detailed step-by-step execution logs
- Automatic screenshot capture
- Requirements coverage
- Test execution trends
- Tag-based filtering

### Configuration

Configuration is managed in `src/test/resources/serenity.properties`:

```properties
serenity.project.name=Hybrid Automation Framework
serenity.outputDirectory=target/site/serenity
serenity.take.screenshots=FOR_FAILURES
serenity.logging=VERBOSE
```

### Generating Serenity Reports

#### Method 1: Maven Command (Recommended)

```bash
# Run tests and generate Serenity report
mvn clean verify

# Or run specific test suite
mvn clean verify -Dcucumber.filter.tags="@smoke"
```

#### Method 2: Separate Report Generation

```bash
# Run tests only
mvn clean test

# Generate report from existing results
mvn serenity:aggregate
```

### Viewing Serenity Reports

After generation, open the report in your browser:

**Location:** `target/site/serenity/index.html`

```bash
# Windows
start target/site/serenity/index.html

# macOS
open target/site/serenity/index.html

# Linux
xdg-open target/site/serenity/index.html
```

### Report Structure

```
target/site/serenity/
├── index.html              # Main dashboard
├── capabilities.html       # Test capabilities/features
├── requirements.html       # Requirements coverage
├── tags.html              # Tag-based view
├── results.html           # Detailed test results
├── history.html           # Test execution history
└── css/                   # Styling resources
```

### Key Report Sections

#### 1. Test Results Dashboard
- Overall pass/fail statistics
- Test execution timeline
- Feature coverage
- Tag distribution

#### 2. Requirements View
- Feature-level organization
- Scenario mapping
- Coverage metrics
- Acceptance criteria tracking

#### 3. Test Details
- Step-by-step execution
- Screenshots (on failures)
- Execution time
- Error messages and stack traces

#### 4. Tags View
- Filter tests by tags (@smoke, @regression, etc.)
- Tag-based statistics
- Cross-tag analysis

### Screenshots

Serenity automatically captures screenshots based on configuration:

```properties
# Screenshot strategies:
serenity.take.screenshots=FOR_FAILURES        # Only on failures (recommended)
serenity.take.screenshots=AFTER_EACH_STEP     # After every step
serenity.take.screenshots=FOR_EACH_ACTION     # After every action
serenity.take.screenshots=DISABLED            # No screenshots
```

### Customization

#### Custom Report Title

```properties
serenity.project.name=My Custom Project Name
```

#### Custom CSS/JavaScript

```properties
serenity.report.custom.css=custom-report.css
serenity.report.custom.js=custom-report.js
```

Place custom files in `src/test/resources/`.

---

## Allure Reports

### Overview

Allure provides modern, interactive test reports with:
- Beautiful, responsive UI
- Test categorization
- Historical trends
- Detailed test execution graphs
- Attachment support
- Integration with issue trackers

### Configuration

Configuration is managed in `src/test/resources/allure.properties`:

```properties
allure.results.directory=target/allure-results
allure.link.issue.pattern=https://github.com/yourproject/issues/{}
allure.link.tms.pattern=https://github.com/yourproject/issues/{}
```

### Installing Allure CLI

#### Option 1: NPM (Recommended)

```bash
npm install -g allure-commandline --save-dev
```

#### Option 2: Manual Download

1. Download from: https://github.com/allure-framework/allure2/releases
2. Extract to a directory
3. Add `bin` directory to PATH

#### Option 3: Package Managers

```bash
# macOS (Homebrew)
brew install allure

# Windows (Scoop)
scoop install allure

# Linux (Debian/Ubuntu)
sudo apt-add-repository ppa:qameta/allure
sudo apt-get update
sudo apt-get install allure
```

### Verify Installation

```bash
allure --version
```

### Generating Allure Reports

#### Step 1: Run Tests

```bash
# Run tests to generate allure-results
mvn clean test

# Or run specific tests
mvn clean test -Dcucumber.filter.tags="@smoke"
```

This creates test results in `target/allure-results/`.

#### Step 2: Generate Report

```bash
# Generate report from results
allure generate target/allure-results --clean -o target/allure-report
```

Options:
- `--clean`: Clean report directory before generation
- `-o`: Output directory for the report

#### Step 3: View Report

**Option A: Open Static Report**

```bash
# Open the generated report
allure open target/allure-report
```

**Option B: Serve Report (Recommended)**

```bash
# Generate and serve report in one command
allure serve target/allure-results
```

This automatically:
1. Generates the report
2. Starts a local web server
3. Opens the report in your default browser

### Report Structure

```
target/allure-report/
├── index.html              # Main dashboard
├── data/                   # Test data
├── history/                # Historical trends
├── export/                 # Export data
└── widgets/                # Dashboard widgets
```

### Key Report Features

#### 1. Overview Dashboard
- Test execution summary
- Success rate
- Duration statistics
- Environment information
- Trend charts

#### 2. Categories
Tests are automatically categorized based on `categories.json`:
- Product Defects
- Test Defects
- Configuration Issues
- Network Issues
- And more...

#### 3. Suites
- Organized by test suites
- Hierarchical view
- Execution timeline
- Retry information

#### 4. Graphs
- Status distribution
- Severity distribution
- Duration trends
- Retry trends

#### 5. Timeline
- Visual test execution timeline
- Parallel execution view
- Duration analysis

#### 6. Behaviors
- BDD-style view
- Feature → Scenario mapping
- Step details

#### 7. Packages
- Java package structure
- Class-level organization

### Test Categorization

Categories are defined in `src/test/resources/categories.json`:

```json
[
  {
    "name": "Product Defects",
    "matchedStatuses": ["failed"],
    "messageRegex": ".*AssertionError.*"
  },
  {
    "name": "Test Defects",
    "matchedStatuses": ["broken"],
    "messageRegex": ".*NullPointerException.*"
  }
]
```

### Attachments

Allure automatically attaches:
- Screenshots (on failures)
- Page source (HTML)
- Logs
- Request/Response data (API tests)

### Historical Trends

To enable historical trends:

```bash
# After first report generation, copy history
cp -r target/allure-report/history target/allure-results/history

# Then generate new report
allure generate target/allure-results --clean -o target/allure-report
```

This preserves test execution history across runs.

### Environment Information

Create `target/allure-results/environment.properties`:

```properties
Browser=Chrome
Browser.Version=120.0
Environment=QA
OS=Windows 11
Java.Version=17
Framework.Version=1.0.0
```

This information appears in the report's environment widget.

### Executor Information (CI/CD)

Create `target/allure-results/executor.json`:

```json
{
  "name": "Jenkins",
  "type": "jenkins",
  "url": "http://jenkins.example.com",
  "buildOrder": 123,
  "buildName": "Build #123",
  "buildUrl": "http://jenkins.example.com/job/test/123",
  "reportUrl": "http://jenkins.example.com/job/test/123/allure"
}
```

---

## Report Comparison

### When to Use Serenity BDD

✅ **Best for:**
- BDD-focused projects
- Living documentation requirements
- Requirements traceability
- Stakeholder communication
- Detailed step-by-step analysis
- Feature-driven development

### When to Use Allure Reports

✅ **Best for:**
- Modern, interactive UI preference
- Detailed categorization needs
- Historical trend analysis
- CI/CD pipeline integration
- Multi-language projects
- Quick visual insights

### Using Both Reports

You can generate both reports for comprehensive coverage:

```bash
# Generate both reports
mvn clean verify
allure serve target/allure-results
```

**Benefits:**
- Serenity for stakeholders and documentation
- Allure for developers and quick analysis
- Complementary insights

---

## CI/CD Integration

### Jenkins Integration

#### Serenity Reports

```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean verify'
            }
        }
        stage('Publish Serenity Report') {
            steps {
                publishHTML([
                    reportDir: 'target/site/serenity',
                    reportFiles: 'index.html',
                    reportName: 'Serenity Report',
                    keepAll: true,
                    alwaysLinkToLastBuild: true
                ])
            }
        }
    }
}
```

#### Allure Reports

Install Allure Jenkins Plugin, then:

```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test'
            }
        }
        stage('Publish Allure Report') {
            steps {
                allure([
                    includeProperties: false,
                    jdk: '',
                    properties: [],
                    reportBuildPolicy: 'ALWAYS',
                    results: [[path: 'target/allure-results']]
                ])
            }
        }
    }
}
```

### GitHub Actions

```yaml
name: Test Automation

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      
      - name: Set up JDK 17
        uses: actions/setup-java@v3
        with:
          java-version: '17'
          distribution: 'temurin'
      
      - name: Run Tests
        run: mvn clean verify
      
      - name: Publish Serenity Report
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: serenity-report
          path: target/site/serenity
      
      - name: Generate Allure Report
        if: always()
        run: |
          npm install -g allure-commandline
          allure generate target/allure-results -o target/allure-report
      
      - name: Publish Allure Report
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: allure-report
          path: target/allure-report
```

### GitLab CI

```yaml
test:
  stage: test
  script:
    - mvn clean verify
    - allure generate target/allure-results -o target/allure-report
  artifacts:
    when: always
    paths:
      - target/site/serenity
      - target/allure-report
    reports:
      junit: target/surefire-reports/TEST-*.xml
```

---

## Troubleshooting

### Common Issues

#### 1. Serenity Report Not Generated

**Problem:** Report directory is empty after `mvn verify`

**Solutions:**
```bash
# Ensure you use 'verify' not 'test'
mvn clean verify

# Check for errors in console output
mvn clean verify -X

# Verify serenity.properties exists
ls src/test/resources/serenity.properties
```

#### 2. Allure Command Not Found

**Problem:** `allure: command not found`

**Solutions:**
```bash
# Install Allure CLI
npm install -g allure-commandline

# Or add to PATH (if manually installed)
export PATH=$PATH:/path/to/allure/bin

# Verify installation
allure --version
```

#### 3. Empty Allure Report

**Problem:** Allure report shows no tests

**Solutions:**
```bash
# Ensure allure-results directory exists and has data
ls -la target/allure-results

# Check if tests actually ran
mvn clean test -X

# Verify allure.properties configuration
cat src/test/resources/allure.properties
```

#### 4. Screenshots Not Appearing

**Problem:** Screenshots missing from reports

**Solutions:**

For Serenity:
```properties
# Check serenity.properties
serenity.take.screenshots=FOR_FAILURES
serenity.store.html.source=true
```

For Allure:
```java
// Ensure @Attachment annotation is used
@Attachment(value = "Screenshot", type = "image/png")
public byte[] saveScreenshot() {
    return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
}
```

#### 5. Report Shows Old Results

**Problem:** Report contains stale test results

**Solutions:**
```bash
# Clean before running tests
mvn clean verify

# For Allure, use --clean flag
allure generate target/allure-results --clean

# Delete old results manually
rm -rf target/allure-results/*
rm -rf target/site/serenity/*
```

#### 6. Out of Memory Errors

**Problem:** `java.lang.OutOfMemoryError` during report generation

**Solutions:**
```bash
# Increase Maven memory
export MAVEN_OPTS="-Xmx2048m -XX:MaxPermSize=512m"

# Or set in pom.xml
<properties>
    <maven.compiler.fork>true</maven.compiler.fork>
    <maven.compiler.maxmem>2048m</maven.compiler.maxmem>
</properties>
```

#### 7. Categories Not Working (Allure)

**Problem:** Test failures not categorized correctly

**Solutions:**
```bash
# Verify categories.json exists
ls src/test/resources/categories.json

# Ensure it's copied to allure-results
cp src/test/resources/categories.json target/allure-results/

# Check JSON syntax
cat src/test/resources/categories.json | python -m json.tool
```

#### 8. Report Not Opening in Browser

**Problem:** Report files exist but won't open

**Solutions:**
```bash
# For Serenity, open directly
start target/site/serenity/index.html  # Windows
open target/site/serenity/index.html   # macOS

# For Allure, use serve command
allure serve target/allure-results

# Check file permissions
chmod -R 755 target/site/serenity
chmod -R 755 target/allure-report
```

---

## Best Practices

### 1. Report Generation Strategy

✅ **Do:**
- Generate reports after every test run
- Use `mvn clean verify` for consistent results
- Archive reports in CI/CD pipelines
- Keep historical data for trend analysis

❌ **Don't:**
- Mix results from different test runs
- Forget to clean old results
- Generate reports without running tests first

### 2. Screenshot Management

✅ **Do:**
```properties
# Use FOR_FAILURES for optimal storage
serenity.take.screenshots=FOR_FAILURES

# Resize images to reduce report size
serenity.resized.image.width=1000
```

❌ **Don't:**
```properties
# Avoid AFTER_EACH_STEP in production (large reports)
serenity.take.screenshots=AFTER_EACH_STEP
```

### 3. Test Categorization

✅ **Do:**
- Define clear categories in categories.json
- Use meaningful regex patterns
- Review and update categories regularly
- Document category meanings

❌ **Don't:**
- Use overly broad regex patterns
- Create too many categories
- Ignore uncategorized failures

### 4. CI/CD Integration

✅ **Do:**
- Publish reports as artifacts
- Set up report retention policies
- Configure automatic report generation
- Use report URLs in notifications

❌ **Don't:**
- Store reports in version control
- Generate reports without cleaning
- Ignore report generation failures

### 5. Report Maintenance

✅ **Do:**
- Review reports regularly
- Archive historical reports
- Monitor report generation time
- Update configurations as needed

❌ **Don't:**
- Let report directories grow indefinitely
- Ignore report generation warnings
- Use default configurations without review

### 6. Performance Optimization

```properties
# Optimize Serenity performance
serenity.compress.filenames=true
serenity.keep.unscaled.screenshots=false
serenity.max.screenshots.per.test=100

# Optimize logging
serenity.logging=NORMAL  # Use VERBOSE only for debugging
```

### 7. Documentation

✅ **Do:**
- Add meaningful test descriptions
- Use clear step definitions
- Include test purpose in comments
- Link to requirements/issues

Example:
```java
@Description("Verify user can login with valid credentials")
@Link(name = "JIRA-123", url = "https://jira.example.com/browse/JIRA-123")
@Severity(SeverityLevel.CRITICAL)
@Test
public void testValidLogin() {
    // Test implementation
}
```

### 8. Report Sharing

✅ **Do:**
- Host reports on accessible servers
- Use short URLs for sharing
- Include report links in notifications
- Set up automatic report distribution

❌ **Don't:**
- Email large report files
- Share local file paths
- Forget to update report links

---

## Quick Reference

### Essential Commands

```bash
# Generate Serenity Report
mvn clean verify

# Generate Allure Report
mvn clean test
allure serve target/allure-results

# Generate Both Reports
mvn clean verify && allure serve target/allure-results

# Clean Everything
mvn clean
rm -rf target/allure-results target/allure-report target/site/serenity

# View Serenity Report
start target/site/serenity/index.html  # Windows
open target/site/serenity/index.html   # macOS

# Generate Allure Report (Static)
allure generate target/allure-results --clean -o target/allure-report
allure open target/allure-report
```

### Report Locations

| Report Type | Location |
|-------------|----------|
| Serenity Results | `target/site/serenity/` |
| Allure Results | `target/allure-results/` |
| Allure Report | `target/allure-report/` |
| Test Results | `target/surefire-reports/` |

### Configuration Files

| File | Purpose |
|------|---------|
| `serenity.properties` | Serenity BDD configuration |
| `allure.properties` | Allure report configuration |
| `categories.json` | Allure test categorization |
| `environment.properties` | Environment information (Allure) |
| `executor.json` | CI/CD executor info (Allure) |

---

## Additional Resources

### Documentation
- [Serenity BDD Official Docs](https://serenity-bdd.github.io/docs/guide/user_guide_intro)
- [Allure Official Docs](https://docs.qameta.io/allure/)
- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)

### Tutorials
- [Serenity BDD Tutorial](https://serenity-bdd.github.io/docs/tutorials/first_steps)
- [Allure Report Tutorial](https://docs.qameta.io/allure/#_get_started)

### Community
- [Serenity BDD Gitter](https://gitter.im/serenity-bdd/serenity-core)
- [Allure GitHub](https://github.com/allure-framework/allure2)

---

## Support

For issues or questions:
1. Check this documentation
2. Review the [Troubleshooting](#troubleshooting) section
3. Check framework logs in `target/` directory
4. Consult official documentation
5. Contact the framework maintainers

---

**Last Updated:** 2026-04-09  
**Framework Version:** 1.0.0  
**Maintained by:** Hybrid Automation Framework Team