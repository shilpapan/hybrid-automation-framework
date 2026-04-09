@web @ui
Feature: Web Login Test
  As a user
  I want to login to the application
  So that I can access the secure area

  Background:
    Given I navigate to the login page

  Scenario: Successful login with valid credentials
    When I enter username "tomsmith"
    And I enter password "SuperSecretPassword!"
    And I click on the login button
    Then I should see the secure area page
    And I should see a success message "You logged into a secure area!"

  Scenario: Failed login with invalid credentials
    When I enter username "invaliduser"
    And I enter password "wrongpassword"
    And I click on the login button
    Then I should see an error message "Your username is invalid!"

  Scenario Outline: Login with multiple credentials
    When I enter username "<username>"
    And I enter password "<password>"
    And I click on the login button
    Then I should see "<expectedMessage>"

    Examples:
      | username    | password              | expectedMessage                      |
      | tomsmith    | SuperSecretPassword!  | You logged into a secure area!       |
      | invaliduser | wrongpassword         | Your username is invalid!            |
      | tomsmith    | wrongpassword         | Your password is invalid!            |