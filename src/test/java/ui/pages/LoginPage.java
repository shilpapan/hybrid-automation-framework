package ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

/**
 * Sample page object representing the login page at
 * https://the-internet.herokuapp.com/login.
 */
public class LoginPage extends BasePage {

    private static final String LOGIN_PAGE_URL = "https://the-internet.herokuapp.com/login";

    @FindBy(how = How.ID, using = "username")
    private WebElement usernameField;

    @FindBy(how = How.ID, using = "password")
    private WebElement passwordField;

    @FindBy(how = How.CSS, using = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(how = How.CSS, using = "div.flash.success")
    private WebElement successMessage;

    /**
     * Creates a new login page instance.
     *
     * @param driver active WebDriver instance
     */
    public LoginPage(final WebDriver driver) {
        super(driver);
    }

    /**
     * Opens the login page URL and waits for the page to load.
     *
     * @return current login page instance for fluent chaining
     */
    public LoginPage open() {
        driver.get(LOGIN_PAGE_URL);
        waitForPageLoad();
        waitForElement(usernameField);
        return this;
    }

    /**
     * Enters the provided username into the username field.
     *
     * @param username username value
     * @return current login page instance for fluent chaining
     */
    public LoginPage enterUsername(final String username) {
        sendKeys(usernameField, username);
        return this;
    }

    /**
     * Enters the provided password into the password field.
     *
     * @param password password value
     * @return current login page instance for fluent chaining
     */
    public LoginPage enterPassword(final String password) {
        sendKeys(passwordField, password);
        return this;
    }

    /**
     * Clicks the login button.
     *
     * @return current login page instance for fluent chaining
     */
    public LoginPage clickLoginButton() {
        click(loginButton);
        waitForPageLoad();
        return this;
    }

    /**
     * Verifies whether login was successful based on the presence of the success message.
     *
     * @return true if login is successful, otherwise false
     */
    public boolean isLoginSuccessful() {
        return isDisplayed(successMessage) && getText(successMessage).contains("You logged into a secure area!");
    }
}

// Made with Bob
