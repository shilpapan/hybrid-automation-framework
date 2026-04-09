@api
Feature: User API Test
  As an API consumer
  I want to interact with the User API
  So that I can retrieve and validate user information

  Background:
    Given the API base URL is "https://jsonplaceholder.typicode.com"

  Scenario: Get user details by ID
    Given I set the endpoint to "/users/1"
    When I send a GET request
    Then the response status code should be 200
    And the response should contain user id 1
    And the response should contain user name "Leanne Graham"
    And the response should contain user email "Sincere@april.biz"

  Scenario: Get all users
    Given I set the endpoint to "/users"
    When I send a GET request
    Then the response status code should be 200
    And the response should be a list of users
    And the response list should contain 10 users

  Scenario: Get user posts
    Given I set the endpoint to "/users/1/posts"
    When I send a GET request
    Then the response status code should be 200
    And the response should be a list of posts
    And all posts should belong to user id 1

  Scenario: Create a new user
    Given I set the endpoint to "/users"
    And I set the request body with:
      | name     | John Doe              |
      | username | johndoe               |
      | email    | johndoe@example.com   |
    When I send a POST request
    Then the response status code should be 201
    And the response should contain user name "John Doe"
    And the response should contain user email "johndoe@example.com"

  Scenario: Update user details
    Given I set the endpoint to "/users/1"
    And I set the request body with:
      | name     | Updated Name          |
      | email    | updated@example.com   |
    When I send a PUT request
    Then the response status code should be 200
    And the response should contain user name "Updated Name"
    And the response should contain user email "updated@example.com"

  Scenario: Delete a user
    Given I set the endpoint to "/users/1"
    When I send a DELETE request
    Then the response status code should be 200

  Scenario Outline: Get user by different IDs
    Given I set the endpoint to "/users/<userId>"
    When I send a GET request
    Then the response status code should be 200
    And the response should contain user id <userId>
    And the response should contain user name "<userName>"

    Examples:
      | userId | userName           |
      | 1      | Leanne Graham      |
      | 2      | Ervin Howell       |
      | 3      | Clementine Bauch   |

  Scenario: Validate user not found
    Given I set the endpoint to "/users/999"
    When I send a GET request
    Then the response status code should be 404