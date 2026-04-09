@mobile @android
Feature: Mobile Login Test
  As a mobile app user
  I want to login to the mobile application
  So that I can access the app features

  Background:
    Given the mobile app is launched

  Scenario: Successful mobile login with valid credentials
    When I enter mobile username "testuser"
    And I enter mobile password "Test@123"
    And I tap on the login button
    Then I should see the home screen
    And I should see welcome message "Welcome, testuser!"

  Scenario: Failed mobile login with invalid credentials
    When I enter mobile username "invaliduser"
    And I enter mobile password "wrongpass"
    And I tap on the login button
    Then I should see mobile error message "Invalid credentials"
    And the login button should be enabled

  Scenario: Login with empty username
    When I enter mobile username ""
    And I enter mobile password "Test@123"
    And I tap on the login button
    Then I should see mobile error message "Username is required"

  Scenario: Login with empty password
    When I enter mobile username "testuser"
    And I enter mobile password ""
    And I tap on the login button
    Then I should see mobile error message "Password is required"

  Scenario: Verify login form elements are displayed
    Then the username field should be displayed
    And the password field should be displayed
    And the login button should be displayed
    And the forgot password link should be displayed

  Scenario: Navigate to forgot password screen
    When I tap on forgot password link
    Then I should see the forgot password screen
    And I should see the email input field

  Scenario Outline: Login with different user types
    When I enter mobile username "<username>"
    And I enter mobile password "<password>"
    And I tap on the login button
    Then I should see "<expectedResult>"

    Examples:
      | username    | password    | expectedResult              |
      | testuser    | Test@123    | Welcome, testuser!          |
      | admin       | Admin@123   | Welcome, admin!             |
      | invaliduser | wrongpass   | Invalid credentials         |

  @ios
  Scenario: iOS specific login test
    Given the iOS app is launched
    When I enter mobile username "iosuser"
    And I enter mobile password "iOS@123"
    And I tap on the login button
    Then I should see the home screen on iOS

  Scenario: Verify password masking
    When I enter mobile password "Test@123"
    Then the password field should be masked
    When I tap on show password icon
    Then the password field should be visible

  Scenario: Login with biometric authentication
    Given biometric authentication is enabled
    When I tap on biometric login button
    And I authenticate with fingerprint
    Then I should see the home screen
    And I should be logged in successfully