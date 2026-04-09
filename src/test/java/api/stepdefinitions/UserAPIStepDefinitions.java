package api.stepdefinitions;

import api.requests.UserAPIRequest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Step definitions for the User API feature.
 * Implements Cucumber steps for API testing using the UserAPIRequest class.
 * 
 * @author Bob
 * @version 1.0
 */
public class UserAPIStepDefinitions {

    private UserAPIRequest userAPIRequest;
    private Response response;
    private String endpoint;
    private String baseURL;
    private Map<String, String> requestBodyMap;

    /**
     * Constructor that initializes the UserAPIRequest instance.
     */
    public UserAPIStepDefinitions() {
        userAPIRequest = new UserAPIRequest();
        requestBodyMap = new HashMap<>();
    }

    /**
     * Sets the API base URL.
     *
     * @param url the base URL for the API
     */
    @Given("the API base URL is {string}")
    public void theAPIBaseURLIs(String url) {
        baseURL = url;
        userAPIRequest.setBaseURI(url);
        attachText("API Base URL", url);
    }

    /**
     * Sets the API endpoint for the request.
     *
     * @param endpointPath the endpoint path
     */
    @Given("I set the endpoint to {string}")
    public void iSetTheEndpointTo(String endpointPath) {
        endpoint = endpointPath;
        attachText("API Endpoint", endpointPath);
    }

    /**
     * Sets the request body with data from a DataTable.
     *
     * @param dataTable the data table containing request body fields
     */
    @And("I set the request body with:")
    public void iSetTheRequestBodyWith(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        requestBodyMap.putAll(data);
        attachText("API Request Body", convertMapToJson(requestBodyMap));
    }

    /**
     * Sends a GET request to the configured endpoint.
     */
    @When("I send a GET request")
    @Step("Send GET request to endpoint")
    public void iSendAGETRequest() {
        attachText("HTTP Method", "GET");
        response = userAPIRequest.get(endpoint);
        Assert.assertNotNull(response, "Response should not be null");
        attachResponseDetails();
    }

    /**
     * Sends a POST request to the configured endpoint with the request body.
     */
    @When("I send a POST request")
    @Step("Send POST request to endpoint")
    public void iSendAPOSTRequest() {
        String jsonBody = convertMapToJson(requestBodyMap);
        attachText("HTTP Method", "POST");
        attachText("API Request Body", jsonBody);
        response = userAPIRequest.post(endpoint, jsonBody);
        Assert.assertNotNull(response, "Response should not be null");
        attachResponseDetails();
    }

    /**
     * Sends a PUT request to the configured endpoint with the request body.
     */
    @When("I send a PUT request")
    @Step("Send PUT request to endpoint")
    public void iSendAPUTRequest() {
        String jsonBody = convertMapToJson(requestBodyMap);
        attachText("HTTP Method", "PUT");
        attachText("API Request Body", jsonBody);
        response = userAPIRequest.put(endpoint, jsonBody);
        Assert.assertNotNull(response, "Response should not be null");
        attachResponseDetails();
    }

    /**
     * Sends a DELETE request to the configured endpoint.
     */
    @When("I send a DELETE request")
    @Step("Send DELETE request to endpoint")
    public void iSendADELETERequest() {
        attachText("HTTP Method", "DELETE");
        response = userAPIRequest.delete(endpoint);
        Assert.assertNotNull(response, "Response should not be null");
        attachResponseDetails();
    }

    /**
     * Validates the response status code.
     *
     * @param expectedStatusCode the expected HTTP status code
     */
    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedStatusCode,
                "Expected status code: " + expectedStatusCode + " but got: " + actualStatusCode);
    }

    /**
     * Validates that the response contains the expected user ID.
     *
     * @param expectedUserId the expected user ID
     */
    @And("the response should contain user id {int}")
    public void theResponseShouldContainUserId(int expectedUserId) {
        int actualUserId = response.jsonPath().getInt("id");
        Assert.assertEquals(actualUserId, expectedUserId,
                "Expected user ID: " + expectedUserId + " but got: " + actualUserId);
    }

    /**
     * Validates that the response contains the expected user name.
     *
     * @param expectedName the expected user name
     */
    @And("the response should contain user name {string}")
    public void theResponseShouldContainUserName(String expectedName) {
        String actualName = response.jsonPath().getString("name");
        Assert.assertEquals(actualName, expectedName,
                "Expected user name: " + expectedName + " but got: " + actualName);
    }

    /**
     * Validates that the response contains the expected user email.
     *
     * @param expectedEmail the expected user email
     */
    @And("the response should contain user email {string}")
    public void theResponseShouldContainUserEmail(String expectedEmail) {
        String actualEmail = response.jsonPath().getString("email");
        Assert.assertEquals(actualEmail, expectedEmail,
                "Expected user email: " + expectedEmail + " but got: " + actualEmail);
    }

    /**
     * Validates that the response is a list of users.
     */
    @And("the response should be a list of users")
    public void theResponseShouldBeAListOfUsers() {
        List<Object> users = response.jsonPath().getList("$");
        Assert.assertNotNull(users, "Users list should not be null");
        Assert.assertTrue(users.size() > 0, "Users list should not be empty");
    }

    /**
     * Validates that the response list contains the expected number of users.
     *
     * @param expectedCount the expected number of users
     */
    @And("the response list should contain {int} users")
    public void theResponseListShouldContainUsers(int expectedCount) {
        List<Object> users = response.jsonPath().getList("$");
        int actualCount = users.size();
        Assert.assertEquals(actualCount, expectedCount,
                "Expected " + expectedCount + " users but got: " + actualCount);
    }

    /**
     * Validates that the response is a list of posts.
     */
    @And("the response should be a list of posts")
    public void theResponseShouldBeAListOfPosts() {
        List<Object> posts = response.jsonPath().getList("$");
        Assert.assertNotNull(posts, "Posts list should not be null");
        Assert.assertTrue(posts.size() > 0, "Posts list should not be empty");
    }

    /**
     * Validates that all posts belong to the specified user ID.
     *
     * @param expectedUserId the expected user ID
     */
    @And("all posts should belong to user id {int}")
    public void allPostsShouldBelongToUserId(int expectedUserId) {
        List<Integer> userIds = response.jsonPath().getList("userId", Integer.class);
        Assert.assertNotNull(userIds, "User IDs list should not be null");
        
        for (Integer userId : userIds) {
            Assert.assertEquals(userId.intValue(), expectedUserId,
                    "Expected all posts to belong to user ID: " + expectedUserId + 
                    " but found post with user ID: " + userId);
        }
    }

    /**
     * Validates that the response contains a specific field with a value.
     *
     * @param fieldName the field name to check
     * @param expectedValue the expected value
     */
    @And("the response should contain {string} with value {string}")
    public void theResponseShouldContainFieldWithValue(String fieldName, String expectedValue) {
        String actualValue = response.jsonPath().getString(fieldName);
        Assert.assertEquals(actualValue, expectedValue,
                "Expected " + fieldName + " to be: " + expectedValue + " but got: " + actualValue);
    }

    /**
     * Validates that the response time is within acceptable limits.
     *
     * @param maxResponseTime the maximum acceptable response time in milliseconds
     */
    @And("the response time should be less than {long} milliseconds")
    public void theResponseTimeShouldBeLessThanMilliseconds(long maxResponseTime) {
        long actualResponseTime = response.getTime();
        Assert.assertTrue(actualResponseTime < maxResponseTime,
                "Expected response time to be less than " + maxResponseTime + 
                "ms but got: " + actualResponseTime + "ms");
    }

    /**
     * Validates that the response contains a specific field.
     *
     * @param fieldName the field name to check
     */
    @And("the response should contain field {string}")
    public void theResponseShouldContainField(String fieldName) {
        Object fieldValue = response.jsonPath().get(fieldName);
        Assert.assertNotNull(fieldValue, "Field '" + fieldName + "' should be present in the response");
    }

    /**
     * Converts a Map to JSON string format.
     *
     * @param map the map to convert
     * @return JSON string representation
     */
    private String convertMapToJson(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "{}";
        }

        StringBuilder json = new StringBuilder("{");
        int count = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (count > 0) {
                json.append(",");
            }
            json.append("\"").append(entry.getKey()).append("\":");
            json.append("\"").append(entry.getValue()).append("\"");
            count++;
        }
        json.append("}");
        return json.toString();
    }

    /**
     * Attaches plain text content to the Allure report.
     *
     * @param name attachment name
     * @param content attachment content
     */
    private void attachText(String name, String content) {
        Allure.addAttachment(name, "text/plain", content == null ? "" : content, ".txt");
    }

    /**
     * Attaches response details to the Allure report.
     */
    private void attachResponseDetails() {
        if (response == null) {
            return;
        }

        attachText("Response Status Code", String.valueOf(response.getStatusCode()));
        attachText("Response Time (ms)", String.valueOf(response.getTime()));
        attachText("API Response Body", response.getBody() == null ? "" : response.getBody().asPrettyString());
    }

    /**
     * Gets the current response object.
     * Useful for debugging and additional validations.
     *
     * @return the current Response object
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Gets the current endpoint.
     *
     * @return the current endpoint path
     */
    public String getEndpoint() {
        return endpoint;
    }

    /**
     * Gets the base URL.
     *
     * @return the base URL
     */
    public String getBaseURL() {
        return baseURL;
    }
}

// Made with Bob