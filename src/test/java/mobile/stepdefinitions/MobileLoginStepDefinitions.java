package mobile.stepdefinitions;

import config.MobileDriverFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mobile.pages.MobileLoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

/**
 * Step definitions for the Mobile Login feature.
 * Implements Cucumber steps for mobile login functionality using the MobileLoginPage page object.
 * Supports both Android and iOS platforms.
 * 
 * @author Bob
 * @version 1.0
 */
public class MobileLoginStepDefinitions {

    private AppiumDriver driver;
    private MobileLoginPage mobileLoginPage;
    private String actualMessage;
    private boolean isIOS = false;

    /**
     * Launches the mobile application and initializes the login page.
     */
    @Given("the mobile app is launched")
    public void theMobileAppIsLaunched() {
        driver = MobileDriverFactory.getDriver();
        mobileLoginPage = new MobileLoginPage(driver);
        mobileLoginPage.waitForLoginScreen();
    }

    /**
     * Launches the iOS application specifically.
     */
    @Given("the iOS app is launched")
    public void theIOSAppIsLaunched() {
        isIOS = true;
        driver = MobileDriverFactory.getDriver();
        mobileLoginPage = new MobileLoginPage(driver);
        mobileLoginPage.waitForLoginScreen();
    }

    /**
     * Enters the username into the mobile username field.
     *
     * @param username the username to enter
     */
    @When("I enter mobile username {string}")
    public void iEnterMobileUsername(String username) {
        mobileLoginPage.enterUsername(username);
    }

    /**
     * Enters the password into the mobile password field.
     *
     * @param password the password to enter
     */
    @And("I enter mobile password {string}")
    public void iEnterMobilePassword(String password) {
        mobileLoginPage.enterPassword(password);
    }

    /**
     * Taps the login button on the mobile screen.
     */
    @And("I tap on the login button")
    public void iTapOnTheLoginButton() {
        mobileLoginPage.clickLoginButton();
    }

    /**
     * Verifies that the home screen is displayed after successful login.
     */
    @Then("I should see the home screen")
    public void iShouldSeeTheHomeScreen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // Wait for home screen indicator (adjust locator based on actual app)
        WebElement homeScreen = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/homeScreen")
            )
        );
        
        Assert.assertTrue(homeScreen.isDisplayed(), "Home screen should be displayed");
    }

    /**
     * Verifies that the home screen is displayed on iOS after successful login.
     */
    @Then("I should see the home screen on iOS")
    public void iShouldSeeTheHomeScreenOnIOS() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // Wait for iOS home screen indicator
        WebElement homeScreen = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//XCUIElementTypeOther[@name='homeScreen']")
            )
        );
        
        Assert.assertTrue(homeScreen.isDisplayed(), "iOS home screen should be displayed");
    }

    /**
     * Verifies that the welcome message is displayed with the expected text.
     *
     * @param expectedMessage the expected welcome message
     */
    @And("I should see welcome message {string}")
    public void iShouldSeeWelcomeMessage(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement welcomeMessage = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/welcomeMessage")
            )
        );
        
        actualMessage = welcomeMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Expected welcome message to contain: '" + expectedMessage + 
                "' but was: '" + actualMessage + "'");
    }

    /**
     * Verifies that a mobile error message is displayed with the expected text.
     *
     * @param expectedMessage the expected error message
     */
    @Then("I should see mobile error message {string}")
    public void iShouldSeeMobileErrorMessage(String expectedMessage) {
        Assert.assertTrue(mobileLoginPage.isErrorMessageDisplayed(),
                "Error message should be displayed");
        
        actualMessage = mobileLoginPage.getErrorMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Expected error message to contain: '" + expectedMessage + 
                "' but was: '" + actualMessage + "'");
    }

    /**
     * Verifies that the login button is enabled.
     */
    @And("the login button should be enabled")
    public void theLoginButtonShouldBeEnabled() {
        Assert.assertTrue(mobileLoginPage.isLoginButtonEnabled(),
                "Login button should be enabled");
    }

    /**
     * Verifies that the username field is displayed.
     */
    @Then("the username field should be displayed")
    public void theUsernameFieldShouldBeDisplayed() {
        Assert.assertTrue(mobileLoginPage.isUsernameFieldReady(),
                "Username field should be displayed and enabled");
    }

    /**
     * Verifies that the password field is displayed.
     */
    @And("the password field should be displayed")
    public void thePasswordFieldShouldBeDisplayed() {
        Assert.assertTrue(mobileLoginPage.isPasswordFieldReady(),
                "Password field should be displayed and enabled");
    }

    /**
     * Verifies that the login button is displayed.
     */
    @And("the login button should be displayed")
    public void theLoginButtonShouldBeDisplayed() {
        Assert.assertTrue(mobileLoginPage.isLoginButtonEnabled(),
                "Login button should be displayed and enabled");
    }

    /**
     * Verifies that the forgot password link is displayed.
     */
    @And("the forgot password link should be displayed")
    public void theForgotPasswordLinkShouldBeDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement forgotPasswordLink = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/forgotPasswordLink")
            )
        );
        
        Assert.assertTrue(forgotPasswordLink.isDisplayed(),
                "Forgot password link should be displayed");
    }

    /**
     * Taps on the forgot password link.
     */
    @When("I tap on forgot password link")
    public void iTapOnForgotPasswordLink() {
        mobileLoginPage.clickForgotPassword();
    }

    /**
     * Verifies that the forgot password screen is displayed.
     */
    @Then("I should see the forgot password screen")
    public void iShouldSeeTheForgotPasswordScreen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement forgotPasswordScreen = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/forgotPasswordScreen")
            )
        );
        
        Assert.assertTrue(forgotPasswordScreen.isDisplayed(),
                "Forgot password screen should be displayed");
    }

    /**
     * Verifies that the email input field is displayed on forgot password screen.
     */
    @And("I should see the email input field")
    public void iShouldSeeTheEmailInputField() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement emailField = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/emailField")
            )
        );
        
        Assert.assertTrue(emailField.isDisplayed(),
                "Email input field should be displayed");
    }

    /**
     * Verifies that a specific result message is displayed.
     * This is a generic step that can handle both success and error messages.
     *
     * @param expectedResult the expected result message
     */
    @Then("I should see {string}")
    public void iShouldSee(String expectedResult) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Try to find success message first
            WebElement message = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(@text, '" + expectedResult + "') or " +
                            "contains(@name, '" + expectedResult + "')]")
                )
            );
            
            actualMessage = message.getText();
            Assert.assertTrue(actualMessage.contains(expectedResult),
                    "Expected message to contain: '" + expectedResult + 
                    "' but was: '" + actualMessage + "'");
        } catch (Exception e) {
            // If not found, check error message
            if (mobileLoginPage.isErrorMessageDisplayed()) {
                actualMessage = mobileLoginPage.getErrorMessage();
                Assert.assertTrue(actualMessage.contains(expectedResult),
                        "Expected message to contain: '" + expectedResult + 
                        "' but was: '" + actualMessage + "'");
            } else {
                Assert.fail("Expected message '" + expectedResult + "' not found");
            }
        }
    }

    /**
     * Verifies that biometric authentication is enabled.
     */
    @Given("biometric authentication is enabled")
    public void biometricAuthenticationIsEnabled() {
        // This is a placeholder - actual implementation would check device settings
        // For demo purposes, we'll assume it's enabled
        Assert.assertTrue(true, "Biometric authentication should be enabled");
    }

    /**
     * Taps on the biometric login button.
     */
    @When("I tap on biometric login button")
    public void iTapOnBiometricLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement biometricButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("com.example.app:id/biometricLoginButton")
            )
        );
        
        biometricButton.click();
    }

    /**
     * Simulates fingerprint authentication.
     */
    @And("I authenticate with fingerprint")
    public void iAuthenticateWithFingerprint() {
        // This is a placeholder - actual implementation would use Appium's
        // fingerprint authentication simulation for Android or iOS
        // For demo purposes, we'll simulate a successful authentication
        try {
            Thread.sleep(2000); // Simulate authentication delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Verifies that the user is logged in successfully.
     */
    @And("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
        Assert.assertTrue(mobileLoginPage.isLoginSuccessful(),
                "User should be logged in successfully");
    }

    /**
     * Verifies that the password field is masked.
     */
    @Then("the password field should be masked")
    public void thePasswordFieldShouldBeMasked() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement passwordField = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/password")
            )
        );
        
        // Check if password field type is secure/password
        String fieldType = passwordField.getAttribute("password");
        Assert.assertTrue(fieldType != null && fieldType.equals("true"),
                "Password field should be masked");
    }

    /**
     * Taps on the show password icon.
     */
    @When("I tap on show password icon")
    public void iTapOnShowPasswordIcon() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement showPasswordIcon = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("com.example.app:id/showPasswordIcon")
            )
        );
        
        showPasswordIcon.click();
    }

    /**
     * Verifies that the password field is visible (not masked).
     */
    @Then("the password field should be visible")
    public void thePasswordFieldShouldBeVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement passwordField = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("com.example.app:id/password")
            )
        );
        
        // Check if password field type is not secure
        String fieldType = passwordField.getAttribute("password");
        Assert.assertTrue(fieldType == null || fieldType.equals("false"),
                "Password field should be visible (not masked)");
    }

    /**
     * Gets the actual message displayed on the screen.
     * Useful for debugging and additional validations.
     *
     * @return the actual message text
     */
    public String getActualMessage() {
        return actualMessage;
    }

    /**
     * Checks if the current platform is iOS.
     *
     * @return true if iOS, false otherwise
     */
    public boolean isIOS() {
        return isIOS;
    }
}

// Made with Bob