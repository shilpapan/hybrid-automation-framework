package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Locale;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Factory class for WebDriver lifecycle management.
 * <p>
 * Supports Chrome, Firefox, and Edge browsers with optional headless execution.
 * Uses {@link ThreadLocal} to provide isolated driver instances for parallel execution.
 * </p>
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();
    private static final Duration IMPLICIT_WAIT = Duration.ofSeconds(10);
    private static final String HEADLESS_PROPERTY = "headless";

    private DriverFactory() {
        // Utility class
    }

    /**
     * Initializes a browser-specific WebDriver instance for the current thread.
     *
     * @param browser browser name such as chrome, firefox, or edge
     * @return initialized {@link WebDriver} instance
     * @throws IllegalArgumentException if the browser is null, empty, or unsupported
     * @throws IllegalStateException if driver initialization fails
     */
    public static WebDriver initializeDriver(final String browser) {
        if (browser == null || browser.trim().isEmpty()) {
            throw new IllegalArgumentException("Browser name must not be null or empty.");
        }

        try {
            final String browserName = browser.trim().toLowerCase(Locale.ROOT);
            final boolean isHeadless = Boolean.parseBoolean(System.getProperty(HEADLESS_PROPERTY, "false"));
            final WebDriver driver;

            switch (browserName) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver(getChromeOptions(isHeadless));
                    break;
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver(getFirefoxOptions(isHeadless));
                    break;
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver(getEdgeOptions(isHeadless));
                    break;
                default:
                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browser + ". Supported browsers are chrome, firefox, and edge.");
            }

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT);
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            DRIVER_THREAD_LOCAL.set(driver);

            return driver;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to initialize WebDriver for browser: " + browser, exception);
        }
    }

    /**
     * Returns the WebDriver instance associated with the current thread.
     *
     * @return current thread's {@link WebDriver}
     * @throws IllegalStateException if the driver has not been initialized
     */
    public static WebDriver getDriver() {
        final WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized for the current thread.");
        }
        return driver;
    }

    /**
     * Quits and removes the WebDriver instance associated with the current thread.
     */
    public static void quitDriver() {
        final WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception exception) {
                throw new IllegalStateException("Failed to quit WebDriver instance cleanly.", exception);
            } finally {
                DRIVER_THREAD_LOCAL.remove();
            }
        }
    }

    private static ChromeOptions getChromeOptions(final boolean isHeadless) {
        final ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");
        if (isHeadless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }
        return options;
    }

    private static FirefoxOptions getFirefoxOptions(final boolean isHeadless) {
        final FirefoxOptions options = new FirefoxOptions();
        if (isHeadless) {
            options.addArguments("-headless");
            options.addArguments("--width=1920");
            options.addArguments("--height=1080");
        }
        return options;
    }

    private static EdgeOptions getEdgeOptions(final boolean isHeadless) {
        final EdgeOptions options = new EdgeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");
        if (isHeadless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }
        return options;
    }
}

// Made with Bob
