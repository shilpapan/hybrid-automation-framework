package api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Cucumber runner for API automation with Serenity integration.
 * <p>
 * This runner class is responsible for executing API test scenarios defined in feature files.
 * It integrates with Serenity BDD for enhanced reporting and Allure for comprehensive test reports.
 * </p>
 * 
 * <p>
 * Configuration:
 * <ul>
 *   <li>Features: Located in src/test/resources/features/api</li>
 *   <li>Step Definitions: Found in api.stepdefinitions package</li>
 *   <li>Hooks: Shared hooks from hooks package</li>
 *   <li>Tags: Executes scenarios tagged with @api or not tagged with @ignore</li>
 *   <li>Reporting: Serenity BDD and Allure reports</li>
 * </ul>
 * </p>
 * 
 * <p>
 * Usage:
 * Run this class as a JUnit test to execute all API feature files.
 * Use tags to filter specific scenarios:
 * - @api: API test scenarios
 * - @smoke: Smoke test scenarios
 * - @regression: Regression test scenarios
 * - @ignore: Scenarios to skip
 * </p>
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/api",
        glue = {"api.stepdefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/api-cucumber-report.html",
                "json:target/cucumber-reports/api-cucumber.json",
                "junit:target/cucumber-reports/api-cucumber.xml",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags = "@api or not @ignore",
        monochrome = true,
        dryRun = false,
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class APIRunner {
    /**
     * Runner class for API feature execution.
     * 
     * This class serves as the entry point for executing API automation tests.
     * It leverages Cucumber's BDD approach combined with Serenity's reporting capabilities
     * to provide clear, business-readable test scenarios and comprehensive test reports.
     * 
     * The runner automatically discovers and executes all feature files in the configured
     * features directory that match the specified tags criteria.
     */
}

// Made with Bob
