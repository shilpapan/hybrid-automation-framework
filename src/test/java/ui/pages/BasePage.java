package ui.pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Objects;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base page class that provides reusable page actions and wait utilities for all web pages.
 */
public class BasePage {

    protected static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Creates a new base page instance and initializes page factory elements.
     *
     * @param driver active WebDriver instance
     * @throws IllegalArgumentException if driver is null
     */
    public BasePage(final WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "WebDriver must not be null.");
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
        PageFactory.initElements(driver, this);
    }

    /**
     * Clicks the provided element after waiting until it becomes clickable.
     *
     * @param element target web element
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if the click action fails
     */
    public BasePage click(final WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to click on the web element.", exception);
        }
    }

    /**
     * Clears the provided element and enters the supplied text.
     *
     * @param element target input element
     * @param text text value to enter
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if text entry fails
     */
    public BasePage sendKeys(final WebElement element, final String text) {
        try {
            WebElement targetElement = wait.until(ExpectedConditions.visibilityOf(element));
            targetElement.clear();
            targetElement.sendKeys(text);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to send keys to the web element.", exception);
        }
    }

    /**
     * Returns the visible text of the provided element.
     *
     * @param element target web element
     * @return element text
     * @throws IllegalStateException if text retrieval fails
     */
    public String getText(final WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to get text from the web element.", exception);
        }
    }

    /**
     * Checks whether the provided element is displayed.
     *
     * @param element target web element
     * @return true if displayed, otherwise false
     */
    public boolean isDisplayed(final WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }

    /**
     * Waits for the provided element to become visible.
     *
     * @param element target web element
     * @return visible web element
     * @throws IllegalStateException if the element does not become visible within timeout
     */
    public WebElement waitForElement(final WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception exception) {
            throw new IllegalStateException("Element was not visible within the configured timeout.", exception);
        }
    }

    /**
     * Waits until the current page is fully loaded.
     *
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if the page does not load within timeout
     */
    public BasePage waitForPageLoad() {
        try {
            ExpectedCondition<Boolean> pageLoadCondition = webDriver ->
                    "complete".equals(((org.openqa.selenium.JavascriptExecutor) webDriver)
                            .executeScript("return document.readyState"));
            wait.until(pageLoadCondition);
            return this;
        } catch (TimeoutException exception) {
            throw new IllegalStateException("Page did not finish loading within the configured timeout.", exception);
        } catch (Exception exception) {
            throw new IllegalStateException("Failed while waiting for page load completion.", exception);
        }
    }

    /**
     * Captures a screenshot and saves it to the specified file path.
     *
     * @param filePath destination file path for the screenshot
     * @return saved screenshot file path
     * @throws IllegalStateException if screenshot capture fails
     */
    public String captureScreenshot(final String filePath) {
        try {
            File screenshotSource = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File screenshotDestination = new File(filePath);
            File parentDirectory = screenshotDestination.getParentFile();
            if (parentDirectory != null && !parentDirectory.exists()) {
                FileUtils.forceMkdir(parentDirectory);
            }
            FileUtils.copyFile(screenshotSource, screenshotDestination);
            return screenshotDestination.getAbsolutePath();
        } catch (IOException | ClassCastException exception) {
            throw new IllegalStateException("Failed to capture screenshot.", exception);
        }
    }

    /**
     * Returns the active WebDriver instance.
     *
     * @return active WebDriver
     */
    public WebDriver getDriver() {
        return driver;
    }
}

// Made with Bob
