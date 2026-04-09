package mobile.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Mobile page object representing a sample login screen.
 * <p>
 * Demonstrates the use of platform-specific element locators using @AndroidFindBy and @iOSXCUITFindBy.
 * Supports both Android and iOS platforms with appropriate locator strategies.
 * </p>
 */
public class MobileLoginPage extends BaseMobilePage {

    // Username field locators for Android and iOS
    @AndroidFindBy(id = "com.example.app:id/username")
    @iOSXCUITFindBy(accessibility = "usernameTextField")
    private WebElement usernameField;

    // Alternative username field locator using xpath
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.example.app:id/username']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='usernameTextField']")
    private WebElement usernameFieldXPath;

    // Password field locators for Android and iOS
    @AndroidFindBy(id = "com.example.app:id/password")
    @iOSXCUITFindBy(accessibility = "passwordTextField")
    private WebElement passwordField;

    // Alternative password field locator using xpath
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.example.app:id/password']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSecureTextField[@name='passwordTextField']")
    private WebElement passwordFieldXPath;

    // Login button locators for Android and iOS
    @AndroidFindBy(id = "com.example.app:id/loginButton")
    @iOSXCUITFindBy(accessibility = "loginButton")
    private WebElement loginButton;

    // Alternative login button locator using xpath
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Login' or @content-desc='Login']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Login']")
    private WebElement loginButtonXPath;

    // Success message locators for Android and iOS
    @AndroidFindBy(id = "com.example.app:id/successMessage")
    @iOSXCUITFindBy(accessibility = "successMessage")
    private WebElement successMessage;

    // Alternative success message locator using xpath
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Login successful')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Login successful')]")
    private WebElement successMessageXPath;

    // Error message locators for Android and iOS
    @AndroidFindBy(id = "com.example.app:id/errorMessage")
    @iOSXCUITFindBy(accessibility = "errorMessage")
    private WebElement errorMessage;

    // Alternative error message locator using accessibility id
    @AndroidFindBy(accessibility = "loginErrorMessage")
    @iOSXCUITFindBy(accessibility = "loginErrorMessage")
    private WebElement errorMessageAccessibility;

    // Forgot password link locators
    @AndroidFindBy(id = "com.example.app:id/forgotPasswordLink")
    @iOSXCUITFindBy(accessibility = "forgotPasswordLink")
    private WebElement forgotPasswordLink;

    // Sign up link locators
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Sign Up']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Sign Up']")
    private WebElement signUpLink;

    /**
     * Creates a new mobile login page instance.
     *
     * @param driver active AppiumDriver instance
     */
    public MobileLoginPage(final AppiumDriver driver) {
        super(driver);
    }

    /**
     * Enters the provided username into the username field.
     * <p>
     * Waits for the field to be visible, clears any existing text, and enters the new username.
     * Hides the keyboard after text entry.
     * </p>
     *
     * @param username username value to enter
     * @return current mobile login page instance for fluent chaining
     * @throws IllegalStateException if username entry fails
     */
    public MobileLoginPage enterUsername(final String username) {
        try {
            sendKeys(usernameField, username);
            hideKeyboard();
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to enter username: " + username, exception);
        }
    }

    /**
     * Enters the provided password into the password field.
     * <p>
     * Waits for the field to be visible, clears any existing text, and enters the new password.
     * Hides the keyboard after text entry.
     * </p>
     *
     * @param password password value to enter
     * @return current mobile login page instance for fluent chaining
     * @throws IllegalStateException if password entry fails
     */
    public MobileLoginPage enterPassword(final String password) {
        try {
            sendKeys(passwordField, password);
            hideKeyboard();
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to enter password.", exception);
        }
    }

    /**
     * Taps the login button to submit credentials.
     * <p>
     * Waits for the button to be clickable before tapping.
     * </p>
     *
     * @return current mobile login page instance for fluent chaining
     * @throws IllegalStateException if login button tap fails
     */
    public MobileLoginPage clickLoginButton() {
        try {
            tap(loginButton);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to click login button.", exception);
        }
    }

    /**
     * Verifies whether login was successful based on the presence of the success message.
     *
     * @return true if login is successful, otherwise false
     */
    public boolean isLoginSuccessful() {
        try {
            return isDisplayed(successMessage) && 
                   getText(successMessage).toLowerCase().contains("success");
        } catch (Exception exception) {
            return false;
        }
    }

    /**
     * Verifies whether an error message is displayed after login attempt.
     *
     * @return true if error message is displayed, otherwise false
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return isDisplayed(errorMessage);
        } catch (Exception exception) {
            return false;
        }
    }

    /**
     * Retrieves the error message text displayed on the login screen.
     *
     * @return error message text, or empty string if not displayed
     */
    public String getErrorMessage() {
        try {
            if (isDisplayed(errorMessage)) {
                return getText(errorMessage);
            }
            return "";
        } catch (Exception exception) {
            return "";
        }
    }

    /**
     * Taps the forgot password link.
     *
     * @return current mobile login page instance for fluent chaining
     * @throws IllegalStateException if forgot password link tap fails
     */
    public MobileLoginPage clickForgotPassword() {
        try {
            tap(forgotPasswordLink);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to click forgot password link.", exception);
        }
    }

    /**
     * Taps the sign up link to navigate to registration screen.
     *
     * @return current mobile login page instance for fluent chaining
     * @throws IllegalStateException if sign up link tap fails
     */
    public MobileLoginPage clickSignUp() {
        try {
            tap(signUpLink);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to click sign up link.", exception);
        }
    }

    /**
     * Performs a complete login operation with username and password.
     * <p>
     * This is a convenience method that combines entering credentials and clicking login.
     * </p>
     *
     * @param username username value
     * @param password password value
     * @return current mobile login page instance for fluent chaining
     */
    public MobileLoginPage performLogin(final String username, final String password) {
        return enterUsername(username)
                .enterPassword(password)
                .clickLoginButton();
    }

    /**
     * Waits for the login screen to be fully loaded.
     * <p>
     * Verifies that key elements (username field, password field, login button) are visible.
     * </p>
     *
     * @return current mobile login page instance for fluent chaining
     * @throws IllegalStateException if login screen does not load properly
     */
    public MobileLoginPage waitForLoginScreen() {
        try {
            waitForElement(usernameField);
            waitForElement(passwordField);
            waitForElement(loginButton);
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Login screen did not load within timeout.", exception);
        }
    }

    /**
     * Clears the username field.
     *
     * @return current mobile login page instance for fluent chaining
     */
    public MobileLoginPage clearUsername() {
        try {
            waitForElement(usernameField).clear();
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to clear username field.", exception);
        }
    }

    /**
     * Clears the password field.
     *
     * @return current mobile login page instance for fluent chaining
     */
    public MobileLoginPage clearPassword() {
        try {
            waitForElement(passwordField).clear();
            return this;
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to clear password field.", exception);
        }
    }

    /**
     * Checks if the username field is displayed and enabled.
     *
     * @return true if username field is ready for input, otherwise false
     */
    public boolean isUsernameFieldReady() {
        try {
            return isDisplayed(usernameField) && usernameField.isEnabled();
        } catch (Exception exception) {
            return false;
        }
    }

    /**
     * Checks if the password field is displayed and enabled.
     *
     * @return true if password field is ready for input, otherwise false
     */
    public boolean isPasswordFieldReady() {
        try {
            return isDisplayed(passwordField) && passwordField.isEnabled();
        } catch (Exception exception) {
            return false;
        }
    }

    /**
     * Checks if the login button is displayed and enabled.
     *
     * @return true if login button is ready to be tapped, otherwise false
     */
    public boolean isLoginButtonEnabled() {
        try {
            return isDisplayed(loginButton) && loginButton.isEnabled();
        } catch (Exception exception) {
            return false;
        }
    }
}

// Made with Bob