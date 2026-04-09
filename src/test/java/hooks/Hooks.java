package hooks;

import config.DriverFactory;
import config.MobileDriverFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cucumber Hooks class for managing test lifecycle across Web, API, and Mobile tests.
 * <p>
 * This class provides Before and After hooks that execute based on scenario tags:
 * <ul>
 *   <li>@web or @ui - Web automation hooks</li>
 *   <li>@api - API testing hooks</li>
 *   <li>@mobile - Mobile automation hooks</li>
 * </ul>
 * </p>
 * <p>
 * Key features:
 * <ul>
 *   <li>Tag-based hook execution for different test types</li>
 *   <li>Automatic driver initialization and cleanup</li>
 *   <li>Screenshot capture on test failure for UI and Mobile tests</li>
 *   <li>Comprehensive logging for test execution tracking</li>
 *   <li>Thread-safe driver management for parallel execution</li>
 * </ul>
 * </p>
 */
public class Hooks {

    private static final Logger LOGGER = LoggerFactory.getLogger(Hooks.class);
    private static final String DEFAULT_BROWSER = "chrome";
    private static final String BROWSER_PROPERTY = "browser";
    private static final String MOBILE_PLATFORM_PROPERTY = "mobile.platform";
    private static final String DEVICE_NAME_PROPERTY = "mobile.deviceName";
    private static final String PLATFORM_VERSION_PROPERTY = "mobile.platformVersion";
    private static final String APP_PATH_PROPERTY = "mobile.appPath";
    private static final String APP_PACKAGE_PROPERTY = "mobile.appPackage";
    private static final String APP_ACTIVITY_PROPERTY = "mobile.appActivity";
    private static final String BUNDLE_ID_PROPERTY = "mobile.bundleId";

    /**
     * Before hook for Web/UI tests tagged with @web or @ui.
     * <p>
     * Initializes WebDriver based on the browser specified in system property 'browser'.
     * Defaults to Chrome if no browser is specified.
     * </p>
     *
     * @param scenario Cucumber scenario object containing scenario metadata
     * @throws IllegalStateException if WebDriver initialization fails
     */
    @Before(value = "@web or @ui", order = 1)
    public void beforeWebScenario(final Scenario scenario) {
        LOGGER.info("========================================");
        LOGGER.info("Starting Web Scenario: {}", scenario.getName());
        LOGGER.info("Tags: {}", scenario.getSourceTagNames());
        LOGGER.info("========================================");

        try {
            final String browser = System.getProperty(BROWSER_PROPERTY, DEFAULT_BROWSER);
            LOGGER.info("Initializing WebDriver with browser: {}", browser);
            
            DriverFactory.initializeDriver(browser);
            LOGGER.info("WebDriver initialized successfully");
        } catch (Exception exception) {
            LOGGER.error("Failed to initialize WebDriver for scenario: {}", scenario.getName(), exception);
            throw new IllegalStateException("WebDriver initialization failed", exception);
        }
    }

    /**
     * After hook for Web/UI tests tagged with @web or @ui.
     * <p>
     * Captures screenshot if the scenario failed and attaches it to the Cucumber report.
     * Quits the WebDriver instance and cleans up resources.
     * </p>
     *
     * @param scenario Cucumber scenario object containing scenario status and metadata
     */
    @After(value = "@web or @ui", order = 1)
    public void afterWebScenario(final Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                LOGGER.warn("Scenario FAILED: {}", scenario.getName());
                captureWebScreenshot(scenario);
            } else {
                LOGGER.info("Scenario PASSED: {}", scenario.getName());
            }
        } catch (Exception exception) {
            LOGGER.error("Error during screenshot capture for scenario: {}", scenario.getName(), exception);
        } finally {
            try {
                LOGGER.info("Quitting WebDriver for scenario: {}", scenario.getName());
                DriverFactory.quitDriver();
                LOGGER.info("WebDriver quit successfully");
            } catch (Exception exception) {
                LOGGER.error("Error while quitting WebDriver", exception);
            }
            LOGGER.info("========================================");
            LOGGER.info("Completed Web Scenario: {}", scenario.getName());
            LOGGER.info("Status: {}", scenario.getStatus());
            LOGGER.info("========================================\n");
        }
    }

    /**
     * Before hook for API tests tagged with @api.
     * <p>
     * Logs the start of API test scenario. No driver initialization required for API tests.
     * </p>
     *
     * @param scenario Cucumber scenario object containing scenario metadata
     */
    @Before(value = "@api", order = 1)
    public void beforeAPIScenario(final Scenario scenario) {
        LOGGER.info("========================================");
        LOGGER.info("Starting API Scenario: {}", scenario.getName());
        LOGGER.info("Tags: {}", scenario.getSourceTagNames());
        LOGGER.info("========================================");
    }

    /**
     * After hook for API tests tagged with @api.
     * <p>
     * Logs the completion and status of API test scenario.
     * </p>
     *
     * @param scenario Cucumber scenario object containing scenario status and metadata
     */
    @After(value = "@api", order = 1)
    public void afterAPIScenario(final Scenario scenario) {
        if (scenario.isFailed()) {
            LOGGER.warn("API Scenario FAILED: {}", scenario.getName());
        } else {
            LOGGER.info("API Scenario PASSED: {}", scenario.getName());
        }
        
        LOGGER.info("========================================");
        LOGGER.info("Completed API Scenario: {}", scenario.getName());
        LOGGER.info("Status: {}", scenario.getStatus());
        LOGGER.info("========================================\n");
    }

    /**
     * Before hook for Mobile tests tagged with @mobile.
     * <p>
     * Initializes AppiumDriver based on the mobile platform specified in system properties.
     * Supports both Android and iOS platforms with multiple initialization strategies:
     * <ul>
     *   <li>Android: Using APK path or app package/activity</li>
     *   <li>iOS: Using app path or bundle ID</li>
     * </ul>
     * </p>
     * <p>
     * Required system properties:
     * <ul>
     *   <li>mobile.platform - "android" or "ios"</li>
     *   <li>mobile.deviceName - Device or emulator name</li>
     *   <li>mobile.platformVersion - OS version</li>
     *   <li>mobile.appPath - Path to app file (or use package/activity for Android, bundleId for iOS)</li>
     * </ul>
     * </p>
     *
     * @param scenario Cucumber scenario object containing scenario metadata
     * @throws IllegalStateException if AppiumDriver initialization fails
     * @throws IllegalArgumentException if required system properties are missing
     */
    @Before(value = "@mobile", order = 1)
    public void beforeMobileScenario(final Scenario scenario) {
        LOGGER.info("========================================");
        LOGGER.info("Starting Mobile Scenario: {}", scenario.getName());
        LOGGER.info("Tags: {}", scenario.getSourceTagNames());
        LOGGER.info("========================================");

        try {
            final String platform = System.getProperty(MOBILE_PLATFORM_PROPERTY);
            final String deviceName = System.getProperty(DEVICE_NAME_PROPERTY);
            final String platformVersion = System.getProperty(PLATFORM_VERSION_PROPERTY);

            if (platform == null || deviceName == null || platformVersion == null) {
                throw new IllegalArgumentException(
                    "Missing required mobile properties. Required: mobile.platform, mobile.deviceName, mobile.platformVersion");
            }

            LOGGER.info("Initializing AppiumDriver - Platform: {}, Device: {}, Version: {}", 
                platform, deviceName, platformVersion);

            if ("android".equalsIgnoreCase(platform)) {
                initializeAndroidDriver(deviceName, platformVersion);
            } else if ("ios".equalsIgnoreCase(platform)) {
                initializeIOSDriver(deviceName, platformVersion);
            } else {
                throw new IllegalArgumentException("Unsupported mobile platform: " + platform);
            }

            LOGGER.info("AppiumDriver initialized successfully");
        } catch (Exception exception) {
            LOGGER.error("Failed to initialize AppiumDriver for scenario: {}", scenario.getName(), exception);
            throw new IllegalStateException("AppiumDriver initialization failed", exception);
        }
    }

    /**
     * After hook for Mobile tests tagged with @mobile.
     * <p>
     * Captures screenshot if the scenario failed and attaches it to the Cucumber report.
     * Quits the AppiumDriver instance and cleans up resources.
     * </p>
     *
     * @param scenario Cucumber scenario object containing scenario status and metadata
     */
    @After(value = "@mobile", order = 1)
    public void afterMobileScenario(final Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                LOGGER.warn("Mobile Scenario FAILED: {}", scenario.getName());
                captureMobileScreenshot(scenario);
            } else {
                LOGGER.info("Mobile Scenario PASSED: {}", scenario.getName());
            }
        } catch (Exception exception) {
            LOGGER.error("Error during screenshot capture for mobile scenario: {}", scenario.getName(), exception);
        } finally {
            try {
                LOGGER.info("Quitting AppiumDriver for scenario: {}", scenario.getName());
                MobileDriverFactory.quitDriver();
                LOGGER.info("AppiumDriver quit successfully");
            } catch (Exception exception) {
                LOGGER.error("Error while quitting AppiumDriver", exception);
            }
            LOGGER.info("========================================");
            LOGGER.info("Completed Mobile Scenario: {}", scenario.getName());
            LOGGER.info("Status: {}", scenario.getStatus());
            LOGGER.info("========================================\n");
        }
    }

    /**
     * Captures screenshot from WebDriver and attaches it to the Cucumber scenario report.
     *
     * @param scenario Cucumber scenario object to attach screenshot to
     */
    private void captureWebScreenshot(final Scenario scenario) {
        try {
            final WebDriver driver = DriverFactory.getDriver();
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot-" + scenario.getName());
            LOGGER.info("Screenshot captured and attached to report for scenario: {}", scenario.getName());
        } catch (Exception exception) {
            LOGGER.error("Failed to capture web screenshot", exception);
        }
    }

    /**
     * Captures screenshot from AppiumDriver and attaches it to the Cucumber scenario report.
     *
     * @param scenario Cucumber scenario object to attach screenshot to
     */
    private void captureMobileScreenshot(final Scenario scenario) {
        try {
            final AppiumDriver driver = MobileDriverFactory.getDriver();
            final byte[] screenshot = driver.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot-" + scenario.getName());
            LOGGER.info("Mobile screenshot captured and attached to report for scenario: {}", scenario.getName());
        } catch (Exception exception) {
            LOGGER.error("Failed to capture mobile screenshot", exception);
        }
    }

    /**
     * Initializes Android AppiumDriver using system properties.
     * <p>
     * Supports two initialization strategies:
     * <ul>
     *   <li>Using APK path (mobile.appPath property)</li>
     *   <li>Using app package and activity (mobile.appPackage and mobile.appActivity properties)</li>
     * </ul>
     * </p>
     *
     * @param deviceName Android device or emulator name
     * @param platformVersion Android OS version
     * @throws IllegalArgumentException if required properties are missing
     */
    private void initializeAndroidDriver(final String deviceName, final String platformVersion) {
        final String appPath = System.getProperty(APP_PATH_PROPERTY);
        final String appPackage = System.getProperty(APP_PACKAGE_PROPERTY);
        final String appActivity = System.getProperty(APP_ACTIVITY_PROPERTY);

        if (appPath != null && !appPath.trim().isEmpty()) {
            LOGGER.info("Initializing Android driver with APK path: {}", appPath);
            MobileDriverFactory.initializeAndroidDriver(deviceName, platformVersion, appPath);
        } else if (appPackage != null && appActivity != null) {
            LOGGER.info("Initializing Android driver with package: {} and activity: {}", appPackage, appActivity);
            MobileDriverFactory.initializeAndroidDriverWithPackage(deviceName, platformVersion, appPackage, appActivity);
        } else {
            throw new IllegalArgumentException(
                "Android initialization requires either mobile.appPath or both mobile.appPackage and mobile.appActivity");
        }
    }

    /**
     * Initializes iOS AppiumDriver using system properties.
     * <p>
     * Supports two initialization strategies:
     * <ul>
     *   <li>Using app path (mobile.appPath property)</li>
     *   <li>Using bundle ID (mobile.bundleId property)</li>
     * </ul>
     * </p>
     *
     * @param deviceName iOS device or simulator name
     * @param platformVersion iOS version
     * @throws IllegalArgumentException if required properties are missing
     */
    private void initializeIOSDriver(final String deviceName, final String platformVersion) {
        final String appPath = System.getProperty(APP_PATH_PROPERTY);
        final String bundleId = System.getProperty(BUNDLE_ID_PROPERTY);

        if (appPath != null && !appPath.trim().isEmpty()) {
            LOGGER.info("Initializing iOS driver with app path: {}", appPath);
            MobileDriverFactory.initializeIOSDriver(deviceName, platformVersion, appPath);
        } else if (bundleId != null && !bundleId.trim().isEmpty()) {
            LOGGER.info("Initializing iOS driver with bundle ID: {}", bundleId);
            MobileDriverFactory.initializeIOSDriverWithBundleId(deviceName, platformVersion, bundleId);
        } else {
            throw new IllegalArgumentException(
                "iOS initialization requires either mobile.appPath or mobile.bundleId");
        }
    }
}

// Made with Bob