package ui.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Cucumber runner for UI automation with Serenity integration.
 * <p>
 * Supports feature execution from the UI feature directory, step definition discovery,
 * Serenity reporting, Allure reporting, and tag-based execution filtering.
 * </p>
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/ui",
        glue = {"ui.stepdefinitions", "hooks"},
        plugin = {
                "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags = "@web or not @ignore",
        monochrome = true
)
public class WebRunner {
    // Runner class for UI feature execution
}

// Made with Bob
