# 🤝 Contributing to Hybrid Automation Framework

Thank you for contributing to the **Hybrid Automation Framework**. This document defines the expected workflow, coding standards, and review requirements for all contributions.

---

## 📚 Table of Contents

- [How to Contribute](#how-to-contribute)
- [Contribution Types](#contribution-types)
- [Development Setup](#development-setup)
- [Code Style Guidelines](#code-style-guidelines)
- [Branch Naming Conventions](#branch-naming-conventions)
- [Commit Message Format](#commit-message-format)
- [Pull Request Process](#pull-request-process)
- [Testing Requirements](#testing-requirements)
- [Documentation Requirements](#documentation-requirements)
- [Review Checklist](#review-checklist)

---

## How to Contribute

You can contribute in several ways:

- 🐛 Fix bugs
- ✨ Add new features
- 📘 Improve documentation
- 🧪 Add or refactor tests
- ⚡ Improve framework reliability, maintainability, or performance
- 🔧 Improve CI/CD, reporting, or configuration support

### Standard contribution flow

1. Fork the repository
2. Create a new branch from `main`
3. Make focused changes
4. Run impacted tests locally
5. Update related documentation
6. Commit using the agreed format
7. Open a pull request
8. Address review comments promptly

---

## Contribution Types

### Bug Fix
Use for:
- broken test flows
- flaky setup issues
- incorrect assertions
- config-related defects
- reporting issues

### Feature Enhancement
Use for:
- new pages, requests, step definitions, runners, utilities, or integrations
- framework extensibility improvements
- new test coverage areas

### Documentation Update
Use for:
- README improvements
- setup clarification
- examples, troubleshooting, or architecture notes
- reporting documentation updates

---

## Development Setup

### Prerequisites
- Java 11
- Maven 3.8+
- Git
- IDE such as IntelliJ IDEA or VS Code
- Appium, Android Studio, or Xcode if working on mobile automation

### Initial setup

```bash
git clone https://github.com/your-org/your-repo.git
cd hybrid-automation-framework
mvn clean install -DskipTests
```

### Validate your environment

```bash
java -version
mvn -version
```

---

## Code Style Guidelines

Follow clean, readable, maintainable Java code practices.

### Java guidelines

- Use meaningful class, method, and variable names
- Keep methods focused and small
- Prefer reusable utility methods over duplicated logic
- Follow existing package organization
- Keep page objects, request classes, and step definitions separated by concern
- Avoid hard-coded test data when configurable or reusable data is possible
- Use comments sparingly and only when they add value
- Maintain consistent indentation and formatting
- Prefer explicit, readable assertions

### Framework-specific guidelines

- **UI logic** belongs in page classes
- **API interaction logic** belongs in request/client classes
- **Mobile interaction logic** belongs in mobile page classes
- **BDD glue logic** belongs in step definition classes
- **Shared setup/teardown** belongs in hooks
- **Configuration values** belong in properties files, not in code
- **Reusable helpers** belong in `utils`

### Test design guidelines

- Write clear BDD scenarios with business-readable language
- Use tags consistently (`@web`, `@api`, `@mobile`, `@smoke`, `@regression`, `@ignore`)
- Keep scenarios independent where possible
- Avoid brittle selectors and unstable waits
- Prefer centralized config access rather than duplicating values

---

## Branch Naming Conventions

Use lowercase branch names with hyphen-separated words.

### Recommended patterns

```text
feature/<short-description>
bugfix/<short-description>
hotfix/<short-description>
docs/<short-description>
refactor/<short-description>
test/<short-description>
ci/<short-description>
```

### Examples

```text
feature/add-payment-api-tests
bugfix/fix-mobile-driver-timeout
docs/update-readme-setup
refactor/cleanup-config-reader
ci/add-nightly-report-publish
```

---

## Commit Message Format

Use a clear, consistent commit message style.

### Preferred format

```text
<type>: <short summary>
```

### Allowed types

- `feat`
- `fix`
- `docs`
- `refactor`
- `test`
- `ci`
- `chore`

### Examples

```text
feat: add retry handling for API requests
fix: resolve null driver issue in hooks
docs: update README with mobile setup steps
refactor: simplify config reader property lookup
test: add regression coverage for user API
ci: publish allure reports to github pages
chore: update dependency versions
```

### Good commit message practices

- Keep summary concise
- Use imperative mood
- Describe what changed, not the entire story
- Split unrelated changes into separate commits

---

## Pull Request Process

### Before opening a PR

Ensure that you have:

- rebased or synced with the latest target branch
- removed debugging code or temporary files
- verified the impacted suites locally
- updated documentation if setup, behavior, or commands changed

### PR title format

```text
[type] Short descriptive title
```

Examples:

```text
[feat] Add API validation for user creation flow
[fix] Correct browser initialization for headless runs
[docs] Improve quick start and reporting documentation
```

### PR description should include

- what changed
- why the change was needed
- affected areas (Web / API / Mobile / Reporting / CI)
- how it was tested
- screenshots or report snippets if relevant
- configuration updates, if any

### Suggested PR template checklist

- [ ] Change is scoped and focused
- [ ] Code follows framework structure
- [ ] Tests added or updated where applicable
- [ ] Local validation completed
- [ ] Documentation updated
- [ ] No sensitive data added
- [ ] No generated reports or build artifacts committed

---

## Testing Requirements

Every contribution must be validated appropriately.

### Minimum expectations

#### For UI changes
Run impacted UI suite or tagged scenarios:

```bash
mvn clean verify -Dtest=WebRunner
```

#### For API changes
Run impacted API suite:

```bash
mvn clean verify -Dtest=APIRunner
```

#### For Mobile changes
Run impacted mobile suite:

```bash
mvn clean verify -Dtest=MobileRunner
```

#### For shared framework changes
Run all relevant suites, and ideally:

```bash
mvn clean verify
```

### Additional expectations

- New features should include test coverage where practical
- Bug fixes should include validation proving the issue is resolved
- Flaky tests should not be merged without investigation
- If a test cannot be run locally, explain why in the PR

---

## Documentation Requirements

Documentation must be updated whenever changes impact:

- setup steps
- dependencies
- commands
- configuration
- folder structure
- report generation
- contributor workflow
- supported platforms or environments

### Files commonly updated

- `README.md`
- `REPORTING.md`
- `CONTRIBUTING.md`
- `CHANGELOG.md`

### Documentation standards

- Keep instructions beginner-friendly
- Use Markdown formatting consistently
- Add command examples where helpful
- Update links if file locations change
- Avoid vague statements; be explicit

---

## Review Checklist

Reviewers and contributors should verify:

- [ ] Code matches the framework architecture
- [ ] Changes are readable and maintainable
- [ ] No unnecessary duplication introduced
- [ ] Test coverage is sufficient for the change
- [ ] Commands in docs are accurate
- [ ] Config updates are documented
- [ ] No secrets, credentials, or local machine paths committed
- [ ] `.gitignore` rules are respected
- [ ] Reports, logs, screenshots, and generated files are not committed

---

## Final Notes

- Keep changes focused and atomic
- Prefer clarity over cleverness
- Preserve framework consistency across Web, API, and Mobile layers
- When unsure, document assumptions in the pull request

Thanks for helping improve the framework 🚀