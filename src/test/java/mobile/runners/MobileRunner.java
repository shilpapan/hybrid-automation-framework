package mobile.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Cucumber runner for Mobile automation with Serenity integration.
 * <p>
 * This runner class is responsible for executing mobile test scenarios defined in feature files.
 * It integrates with Serenity BDD for enhanced reporting and Allure for comprehensive test reports.
 * Supports both Android and iOS mobile platforms through Appium.
 * </p>
 * 
 * <p>
 * Configuration:
 * <ul>
 *   <li>Features: Located in src/test/resources/features/mobile</li>
 *   <li>Step Definitions: Found in mobile.stepdefinitions package</li>
 *   <li>Hooks: Shared hooks from hooks package for setup and teardown</li>
 *   <li>Tags: Executes scenarios tagged with @mobile or not tagged with @ignore</li>
 *   <li>Reporting: Serenity BDD and Allure reports with screenshots</li>
 * </ul>
 * </p>
 * 
 * <p>
 * Usage:
 * Run this class as a JUnit test to execute all mobile feature files.
 * Use tags to filter specific scenarios:
 * - @mobile: Mobile test scenarios (both Android and iOS)
 * - @android: Android-specific test scenarios
 * - @ios: iOS-specific test scenarios
 * - @smoke: Smoke test scenarios
 * - @regression: Regression test scenarios
 * - @ignore: Scenarios to skip
 * </p>
 * 
 * <p>
 * Prerequisites:
 * <ul>
 *   <li>Appium server must be running (default: http://127.0.0.1:4723)</li>
 *   <li>Android SDK/iOS Xcode properly configured</li>
 *   <li>Device/Emulator/Simulator must be available and configured</li>
 *   <li>Application APK/IPA must be available at specified path</li>
 * </ul>
 * </p>
 * 
 * <p>
 * System Properties:
 * <ul>
 *   <li>appium.server.url: Appium server URL (default: http://127.0.0.1:4723)</li>
 *   <li>platform: Target platform - android or ios</li>
 *   <li>deviceName: Name of the device/emulator/simulator</li>
 *   <li>platformVersion: OS version of the target platform</li>
 *   <li>appPath: Absolute path to the application file (APK/IPA)</li>
 * </ul>
 * </p>
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/mobile",
        glue = {"mobile.stepdefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/mobile-cucumber-report.html",
                "json:target/cucumber-reports/mobile-cucumber.json",
                "junit:target/cucumber-reports/mobile-cucumber.xml",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags = "@mobile or not @ignore",
        monochrome = true,
        dryRun = false,
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class MobileRunner {
    /**
     * Runner class for Mobile feature execution.
     * 
     * This class serves as the entry point for executing mobile automation tests
     * on Android and iOS platforms using Appium. It leverages Cucumber's BDD approach
     * combined with Serenity's reporting capabilities to provide clear, business-readable
     * test scenarios and comprehensive test reports with mobile-specific features like
     * screenshots and device logs.
     * 
     * The runner automatically discovers and executes all feature files in the configured
     * features directory that match the specified tags criteria. It supports parallel
     * execution across multiple devices when configured appropriately.
     * 
     * Example Maven command to run mobile tests:
     * <pre>
     * mvn clean verify -Dtest=MobileRunner -Dplatform=android -DdeviceName="Pixel 5" 
     *     -DplatformVersion="13.0" -DappPath="/path/to/app.apk"
     * </pre>
     * 
     * Example Maven command with tags:
     * <pre>
     * mvn clean verify -Dtest=MobileRunner -Dcucumber.filter.tags="@smoke and @android"
     * </pre>
     * 
     * The runner integrates seamlessly with CI/CD pipelines and supports execution
     * on cloud-based mobile testing platforms like BrowserStack, Sauce Labs, or AWS Device Farm.
     */
}

// Made with Bob