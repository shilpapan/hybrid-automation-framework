package ui.stepdefinitions;

import config.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import ui.pages.LoginPage;

import java.time.Duration;

/**
 * Step definitions for the Login feature.
 * Implements Cucumber steps for web login functionality using the LoginPage page object.
 * 
 * @author Bob
 * @version 1.0
 */
public class LoginStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;
    private String actualMessage;

    /**
     * Navigates to the login page.
     * Initializes the WebDriver and LoginPage instances.
     */
    @Given("I navigate to the login page")
    public void iNavigateToTheLoginPage() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    /**
     * Enters the username into the username field.
     *
     * @param username the username to enter
     */
    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        loginPage.enterUsername(username);
    }

    /**
     * Enters the password into the password field.
     *
     * @param password the password to enter
     */
    @And("I enter password {string}")
    public void iEnterPassword(String password) {
        loginPage.enterPassword(password);
    }

    /**
     * Clicks the login button to submit the login form.
     */
    @And("I click on the login button")
    public void iClickOnTheLoginButton() {
        loginPage.clickLoginButton();
    }

    /**
     * Verifies that the secure area page is displayed after successful login.
     * Checks for the presence of the logout button as an indicator.
     */
    @Then("I should see the secure area page")
    public void iShouldSeeTheSecureAreaPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement secureArea = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("content"))
        );
        Assert.assertTrue(secureArea.isDisplayed(), "Secure area page is not displayed");
        
        // Verify URL contains 'secure'
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("secure"), 
            "Expected URL to contain 'secure' but was: " + currentUrl);
    }

    /**
     * Verifies that the success message is displayed with the expected text.
     *
     * @param expectedMessage the expected success message text
     */
    @And("I should see a success message {string}")
    public void iShouldSeeASuccessMessage(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement flashMessage = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.flash.success"))
        );
        
        actualMessage = flashMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
            "Expected message to contain: '" + expectedMessage + "' but was: '" + actualMessage + "'");
    }

    /**
     * Verifies that an error message is displayed with the expected text.
     *
     * @param expectedMessage the expected error message text
     */
    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessage(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement flashMessage = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.flash.error"))
        );
        
        actualMessage = flashMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
            "Expected error message to contain: '" + expectedMessage + "' but was: '" + actualMessage + "'");
    }

    /**
     * Verifies that a message (success or error) is displayed with the expected text.
     * This is a generic step that can handle both success and error messages.
     *
     * @param expectedMessage the expected message text
     */
    @Then("I should see {string}")
    public void iShouldSee(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Try to find either success or error message
        WebElement flashMessage = null;
        try {
            flashMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.flash"))
            );
        } catch (Exception e) {
            Assert.fail("No flash message found on the page");
        }
        
        actualMessage = flashMessage.getText();
        Assert.assertTrue(actualMessage.contains(expectedMessage), 
            "Expected message to contain: '" + expectedMessage + "' but was: '" + actualMessage + "'");
    }

    /**
     * Gets the actual message displayed on the page.
     * Useful for debugging and additional validations.
     *
     * @return the actual message text
     */
    public String getActualMessage() {
        return actualMessage;
    }
}

// Made with Bob