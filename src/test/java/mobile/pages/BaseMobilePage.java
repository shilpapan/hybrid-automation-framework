package mobile.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;
import java.util.Objects;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base page class that provides reusable mobile actions and wait utilities for all mobile pages.
 * <p>
 * Includes mobile-specific gestures such as swipe, scroll, and tap operations.
 * Uses AppiumFieldDecorator for proper mobile element initialization.
 * </p>
 */
public class BaseMobilePage {

    protected static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);
    protected static final Duration SWIPE_DURATION = Duration.ofMillis(800);

    protected final AppiumDriver driver;
    protected final WebDriverWait wait;

    /**
     * Creates a new base mobile page instance and initializes page factory elements.
     *
     * @param driver active AppiumDriver instance
     * @throws IllegalArgumentException if driver is null
     */
    public BaseMobilePage(final AppiumDriver driver) {
        this.driver = Objects.requireNonNull(driver, "AppiumDriver must not be null.");
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
        PageFactory.initElements(new AppiumFieldDecorator(driver, DEFAULT_TIMEOUT), this);
    }

    /**
     * Taps on the provided mobile element after waiting until it becomes clickable.
     *
     * @param element target mobile element
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if the tap action fails
     */
    public BaseMobilePage tap(final WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to tap on the mobile element.", exception);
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
    public BaseMobilePage sendKeys(final WebElement element, final String text) {
        try {
            WebElement targetElement = wait.until(ExpectedConditions.visibilityOf(element));
            targetElement.clear();
            targetElement.sendKeys(text);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to send keys to the mobile element.", exception);
        }
    }

    /**
     * Returns the visible text of the provided element.
     *
     * @param element target mobile element
     * @return element text
     * @throws IllegalStateException if text retrieval fails
     */
    public String getText(final WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to get text from the mobile element.", exception);
        }
    }

    /**
     * Checks whether the provided element is displayed.
     *
     * @param element target mobile element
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
     * @param element target mobile element
     * @return visible mobile element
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
     * Waits for the provided element to become invisible.
     *
     * @param element target mobile element
     * @return true if element becomes invisible, false otherwise
     */
    public boolean waitForElementToDisappear(final WebElement element) {
        try {
            return wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (TimeoutException exception) {
            return false;
        }
    }

    /**
     * Performs a vertical swipe up gesture on the screen.
     * <p>
     * Swipes from 80% of screen height to 20% of screen height.
     * </p>
     *
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if swipe operation fails
     */
    public BaseMobilePage swipeUp() {
        try {
            final Dimension size = driver.manage().window().getSize();
            final int startX = size.width / 2;
            final int startY = (int) (size.height * 0.8);
            final int endY = (int) (size.height * 0.2);

            performSwipe(startX, startY, startX, endY);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to perform swipe up gesture.", exception);
        }
    }

    /**
     * Performs a vertical swipe down gesture on the screen.
     * <p>
     * Swipes from 20% of screen height to 80% of screen height.
     * </p>
     *
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if swipe operation fails
     */
    public BaseMobilePage swipeDown() {
        try {
            final Dimension size = driver.manage().window().getSize();
            final int startX = size.width / 2;
            final int startY = (int) (size.height * 0.2);
            final int endY = (int) (size.height * 0.8);

            performSwipe(startX, startY, startX, endY);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to perform swipe down gesture.", exception);
        }
    }

    /**
     * Performs a horizontal swipe left gesture on the screen.
     * <p>
     * Swipes from 80% of screen width to 20% of screen width.
     * </p>
     *
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if swipe operation fails
     */
    public BaseMobilePage swipeLeft() {
        try {
            final Dimension size = driver.manage().window().getSize();
            final int startX = (int) (size.width * 0.8);
            final int endX = (int) (size.width * 0.2);
            final int startY = size.height / 2;

            performSwipe(startX, startY, endX, startY);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to perform swipe left gesture.", exception);
        }
    }

    /**
     * Performs a horizontal swipe right gesture on the screen.
     * <p>
     * Swipes from 20% of screen width to 80% of screen width.
     * </p>
     *
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if swipe operation fails
     */
    public BaseMobilePage swipeRight() {
        try {
            final Dimension size = driver.manage().window().getSize();
            final int startX = (int) (size.width * 0.2);
            final int endX = (int) (size.width * 0.8);
            final int startY = size.height / 2;

            performSwipe(startX, startY, endX, startY);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to perform swipe right gesture.", exception);
        }
    }

    /**
     * Scrolls to the specified element by performing multiple swipe up gestures.
     * <p>
     * Attempts to scroll up to the maximum number of swipes to find the element.
     * </p>
     *
     * @param element target element to scroll to
     * @param maxSwipes maximum number of swipe attempts
     * @return current page instance for fluent chaining
     * @throws IllegalStateException if element is not found after maximum swipes
     */
    public BaseMobilePage scrollToElement(final WebElement element, final int maxSwipes) {
        try {
            for (int i = 0; i < maxSwipes; i++) {
                if (isElementPresent(element)) {
                    return this;
                }
                swipeUp();
                Thread.sleep(500); // Brief pause between swipes
            }
            throw new IllegalStateException(
                    "Element not found after " + maxSwipes + " scroll attempts.");
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Scroll operation was interrupted.", exception);
        }
    }

    /**
     * Scrolls to the specified element using default maximum swipes (5).
     *
     * @param element target element to scroll to
     * @return current page instance for fluent chaining
     */
    public BaseMobilePage scrollToElement(final WebElement element) {
        return scrollToElement(element, 5);
    }

    /**
     * Hides the mobile keyboard if it is currently displayed.
     *
     * @return current page instance for fluent chaining
     */
    public BaseMobilePage hideKeyboard() {
        try {
            // Use executeScript as a cross-platform solution for hiding keyboard
            driver.executeScript("mobile: hideKeyboard");
            return this;
        } catch (Exception exception) {
            // Keyboard might not be shown or method not supported
            // Silently ignore as this is expected behavior
            return this;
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
            File screenshotSource = driver.getScreenshotAs(OutputType.FILE);
            File screenshotDestination = new File(filePath);
            File parentDirectory = screenshotDestination.getParentFile();
            if (parentDirectory != null && !parentDirectory.exists()) {
                FileUtils.forceMkdir(parentDirectory);
            }
            FileUtils.copyFile(screenshotSource, screenshotDestination);
            return screenshotDestination.getAbsolutePath();
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to capture mobile screenshot.", exception);
        }
    }

    /**
     * Returns the active AppiumDriver instance.
     *
     * @return active AppiumDriver
     */
    public AppiumDriver getDriver() {
        return driver;
    }

    /**
     * Performs a swipe gesture from start coordinates to end coordinates.
     * <p>
     * Uses W3C Actions API with PointerInput for modern Appium compatibility.
     * </p>
     *
     * @param startX starting X coordinate
     * @param startY starting Y coordinate
     * @param endX ending X coordinate
     * @param endY ending Y coordinate
     */
    private void performSwipe(final int startX, final int startY, final int endX, final int endY) {
        try {
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1)
                    .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                    .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(finger.createPointerMove(SWIPE_DURATION, PointerInput.Origin.viewport(), endX, endY))
                    .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(swipe));
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to perform swipe gesture.", exception);
        }
    }

    /**
     * Checks if an element is present without throwing an exception.
     *
     * @param element target element to check
     * @return true if element is present, false otherwise
     */
    private boolean isElementPresent(final WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }
}

// Made with Bob