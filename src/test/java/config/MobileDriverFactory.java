package config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;

/**
 * Factory class for AppiumDriver lifecycle management.
 * <p>
 * Supports Android and iOS mobile platforms with configuration for both real devices and emulators.
 * Uses {@link ThreadLocal} to provide isolated driver instances for parallel execution.
 * </p>
 */
public final class MobileDriverFactory {

    private static final ThreadLocal<AppiumDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();
    private static final Duration IMPLICIT_WAIT = Duration.ofSeconds(10);
    private static final String DEFAULT_APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final String APPIUM_SERVER_URL_PROPERTY = "appium.server.url";

    private MobileDriverFactory() {
        // Utility class
    }

    /**
     * Initializes an Android AppiumDriver instance for the current thread.
     *
     * @param deviceName name of the Android device or emulator
     * @param platformVersion Android OS version (e.g., "13.0", "12.0")
     * @param appPath absolute path to the APK file
     * @return initialized {@link AndroidDriver} instance
     * @throws IllegalArgumentException if any parameter is null or empty
     * @throws IllegalStateException if driver initialization fails
     */
    public static AppiumDriver initializeAndroidDriver(
            final String deviceName,
            final String platformVersion,
            final String appPath) {
        
        validateParameter(deviceName, "Device name");
        validateParameter(platformVersion, "Platform version");
        validateParameter(appPath, "App path");

        try {
            final UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setApp(new File(appPath).getAbsolutePath());
            options.setAutomationName("UiAutomator2");
            options.setAutoGrantPermissions(true);
            options.setNoReset(false);
            options.setFullReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(300));

            final URL appiumServerUrl = getAppiumServerUrl();
            final AppiumDriver driver = new AndroidDriver(appiumServerUrl, options);
            
            configureDriver(driver);
            DRIVER_THREAD_LOCAL.set(driver);

            return driver;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Failed to initialize Android driver for device: " + deviceName, exception);
        }
    }

    /**
     * Initializes an Android AppiumDriver instance with custom capabilities.
     *
     * @param deviceName name of the Android device or emulator
     * @param platformVersion Android OS version
     * @param appPackage application package name (e.g., "com.example.app")
     * @param appActivity main activity name (e.g., ".MainActivity")
     * @return initialized {@link AndroidDriver} instance
     * @throws IllegalArgumentException if any parameter is null or empty
     * @throws IllegalStateException if driver initialization fails
     */
    public static AppiumDriver initializeAndroidDriverWithPackage(
            final String deviceName,
            final String platformVersion,
            final String appPackage,
            final String appActivity) {
        
        validateParameter(deviceName, "Device name");
        validateParameter(platformVersion, "Platform version");
        validateParameter(appPackage, "App package");
        validateParameter(appActivity, "App activity");

        try {
            final UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setAppPackage(appPackage);
            options.setAppActivity(appActivity);
            options.setAutomationName("UiAutomator2");
            options.setAutoGrantPermissions(true);
            options.setNoReset(false);
            options.setFullReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(300));

            final URL appiumServerUrl = getAppiumServerUrl();
            final AppiumDriver driver = new AndroidDriver(appiumServerUrl, options);
            
            configureDriver(driver);
            DRIVER_THREAD_LOCAL.set(driver);

            return driver;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Failed to initialize Android driver for package: " + appPackage, exception);
        }
    }

    /**
     * Initializes an iOS AppiumDriver instance for the current thread.
     *
     * @param deviceName name of the iOS device or simulator
     * @param platformVersion iOS version (e.g., "16.0", "15.5")
     * @param appPath absolute path to the .app or .ipa file
     * @return initialized {@link IOSDriver} instance
     * @throws IllegalArgumentException if any parameter is null or empty
     * @throws IllegalStateException if driver initialization fails
     */
    public static AppiumDriver initializeIOSDriver(
            final String deviceName,
            final String platformVersion,
            final String appPath) {
        
        validateParameter(deviceName, "Device name");
        validateParameter(platformVersion, "Platform version");
        validateParameter(appPath, "App path");

        try {
            final XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setApp(new File(appPath).getAbsolutePath());
            options.setAutomationName("XCUITest");
            options.setAutoAcceptAlerts(true);
            options.setNoReset(false);
            options.setFullReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(300));

            final URL appiumServerUrl = getAppiumServerUrl();
            final AppiumDriver driver = new IOSDriver(appiumServerUrl, options);
            
            configureDriver(driver);
            DRIVER_THREAD_LOCAL.set(driver);

            return driver;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Failed to initialize iOS driver for device: " + deviceName, exception);
        }
    }

    /**
     * Initializes an iOS AppiumDriver instance with bundle ID.
     *
     * @param deviceName name of the iOS device or simulator
     * @param platformVersion iOS version
     * @param bundleId application bundle identifier (e.g., "com.example.app")
     * @return initialized {@link IOSDriver} instance
     * @throws IllegalArgumentException if any parameter is null or empty
     * @throws IllegalStateException if driver initialization fails
     */
    public static AppiumDriver initializeIOSDriverWithBundleId(
            final String deviceName,
            final String platformVersion,
            final String bundleId) {
        
        validateParameter(deviceName, "Device name");
        validateParameter(platformVersion, "Platform version");
        validateParameter(bundleId, "Bundle ID");

        try {
            final XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setBundleId(bundleId);
            options.setAutomationName("XCUITest");
            options.setAutoAcceptAlerts(true);
            options.setNoReset(false);
            options.setFullReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(300));

            final URL appiumServerUrl = getAppiumServerUrl();
            final AppiumDriver driver = new IOSDriver(appiumServerUrl, options);
            
            configureDriver(driver);
            DRIVER_THREAD_LOCAL.set(driver);

            return driver;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Failed to initialize iOS driver for bundle: " + bundleId, exception);
        }
    }

    /**
     * Returns the AppiumDriver instance associated with the current thread.
     *
     * @return current thread's {@link AppiumDriver}
     * @throws IllegalStateException if the driver has not been initialized
     */
    public static AppiumDriver getDriver() {
        final AppiumDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException("AppiumDriver is not initialized for the current thread.");
        }
        return driver;
    }

    /**
     * Quits and removes the AppiumDriver instance associated with the current thread.
     */
    public static void quitDriver() {
        final AppiumDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception exception) {
                throw new IllegalStateException("Failed to quit AppiumDriver instance cleanly.", exception);
            } finally {
                DRIVER_THREAD_LOCAL.remove();
            }
        }
    }

    /**
     * Configures common driver settings such as timeouts.
     *
     * @param driver AppiumDriver instance to configure
     */
    private static void configureDriver(final AppiumDriver driver) {
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT);
    }

    /**
     * Retrieves the Appium server URL from system property or uses default.
     *
     * @return Appium server URL
     * @throws IllegalStateException if URL is malformed
     */
    private static URL getAppiumServerUrl() {
        try {
            final String serverUrl = System.getProperty(APPIUM_SERVER_URL_PROPERTY, DEFAULT_APPIUM_SERVER_URL);
            return new URL(serverUrl);
        } catch (MalformedURLException exception) {
            throw new IllegalStateException("Invalid Appium server URL.", exception);
        }
    }

    /**
     * Validates that a parameter is not null or empty.
     *
     * @param parameter parameter value to validate
     * @param parameterName name of the parameter for error messages
     * @throws IllegalArgumentException if parameter is null or empty
     */
    private static void validateParameter(final String parameter, final String parameterName) {
        if (parameter == null || parameter.trim().isEmpty()) {
            throw new IllegalArgumentException(parameterName + " must not be null or empty.");
        }
    }
}

// Made with Bob