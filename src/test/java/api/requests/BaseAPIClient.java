package api.requests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base API Client class that provides common HTTP methods and Rest Assured configuration.
 * This class serves as the foundation for all API request classes in the framework.
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
public class BaseAPIClient {
    
    private static final Logger logger = LoggerFactory.getLogger(BaseAPIClient.class);
    protected static String baseURI;
    
    /**
     * Constructor that initializes Rest Assured with default configurations.
     */
    public BaseAPIClient() {
        configureRestAssured();
    }
    
    /**
     * Configures Rest Assured with default settings including logging and content type.
     */
    private void configureRestAssured() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RestAssured.baseURI = baseURI != null ? baseURI : "";
    }
    
    /**
     * Sets the base URI for API requests dynamically.
     * 
     * @param uri The base URI to be set
     */
    public void setBaseURI(String uri) {
        baseURI = uri;
        RestAssured.baseURI = uri;
        logger.info("Base URI set to: {}", uri);
    }
    
    /**
     * Gets the current base URI.
     * 
     * @return The current base URI
     */
    public String getBaseURI() {
        return baseURI;
    }
    
    /**
     * Creates a request specification with default headers and content type.
     * 
     * @return RequestSpecification with default configuration
     */
    protected RequestSpecification getRequestSpecification() {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .log().all();
    }
    
    /**
     * Performs a GET request to the specified endpoint.
     * 
     * @param endpoint The API endpoint path
     * @return Response object containing the API response
     */
    public Response get(String endpoint) {
        try {
            logger.info("Executing GET request to endpoint: {}", endpoint);
            Response response = getRequestSpecification()
                    .when()
                    .get(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("GET request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing GET request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute GET request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a POST request to the specified endpoint without a request body.
     * 
     * @param endpoint The API endpoint path
     * @return Response object containing the API response
     */
    public Response post(String endpoint) {
        try {
            logger.info("Executing POST request to endpoint: {}", endpoint);
            Response response = getRequestSpecification()
                    .when()
                    .post(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("POST request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing POST request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute POST request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a POST request to the specified endpoint with a request body.
     * 
     * @param endpoint The API endpoint path
     * @param body The request body as a String (JSON format)
     * @return Response object containing the API response
     */
    public Response post(String endpoint, String body) {
        try {
            logger.info("Executing POST request to endpoint: {} with body", endpoint);
            Response response = getRequestSpecification()
                    .body(body)
                    .when()
                    .post(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("POST request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing POST request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute POST request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a POST request to the specified endpoint with an object as request body.
     * 
     * @param endpoint The API endpoint path
     * @param body The request body as an Object (will be serialized to JSON)
     * @return Response object containing the API response
     */
    public Response post(String endpoint, Object body) {
        try {
            logger.info("Executing POST request to endpoint: {} with object body", endpoint);
            Response response = getRequestSpecification()
                    .body(body)
                    .when()
                    .post(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("POST request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing POST request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute POST request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a PUT request to the specified endpoint without a request body.
     * 
     * @param endpoint The API endpoint path
     * @return Response object containing the API response
     */
    public Response put(String endpoint) {
        try {
            logger.info("Executing PUT request to endpoint: {}", endpoint);
            Response response = getRequestSpecification()
                    .when()
                    .put(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("PUT request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing PUT request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute PUT request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a PUT request to the specified endpoint with a request body.
     * 
     * @param endpoint The API endpoint path
     * @param body The request body as a String (JSON format)
     * @return Response object containing the API response
     */
    public Response put(String endpoint, String body) {
        try {
            logger.info("Executing PUT request to endpoint: {} with body", endpoint);
            Response response = getRequestSpecification()
                    .body(body)
                    .when()
                    .put(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("PUT request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing PUT request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute PUT request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a PUT request to the specified endpoint with an object as request body.
     * 
     * @param endpoint The API endpoint path
     * @param body The request body as an Object (will be serialized to JSON)
     * @return Response object containing the API response
     */
    public Response put(String endpoint, Object body) {
        try {
            logger.info("Executing PUT request to endpoint: {} with object body", endpoint);
            Response response = getRequestSpecification()
                    .body(body)
                    .when()
                    .put(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("PUT request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing PUT request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute PUT request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a PATCH request to the specified endpoint without a request body.
     * 
     * @param endpoint The API endpoint path
     * @return Response object containing the API response
     */
    public Response patch(String endpoint) {
        try {
            logger.info("Executing PATCH request to endpoint: {}", endpoint);
            Response response = getRequestSpecification()
                    .when()
                    .patch(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("PATCH request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing PATCH request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute PATCH request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a PATCH request to the specified endpoint with a request body.
     * 
     * @param endpoint The API endpoint path
     * @param body The request body as a String (JSON format)
     * @return Response object containing the API response
     */
    public Response patch(String endpoint, String body) {
        try {
            logger.info("Executing PATCH request to endpoint: {} with body", endpoint);
            Response response = getRequestSpecification()
                    .body(body)
                    .when()
                    .patch(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("PATCH request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing PATCH request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute PATCH request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a PATCH request to the specified endpoint with an object as request body.
     * 
     * @param endpoint The API endpoint path
     * @param body The request body as an Object (will be serialized to JSON)
     * @return Response object containing the API response
     */
    public Response patch(String endpoint, Object body) {
        try {
            logger.info("Executing PATCH request to endpoint: {} with object body", endpoint);
            Response response = getRequestSpecification()
                    .body(body)
                    .when()
                    .patch(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("PATCH request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing PATCH request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute PATCH request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Performs a DELETE request to the specified endpoint.
     * 
     * @param endpoint The API endpoint path
     * @return Response object containing the API response
     */
    public Response delete(String endpoint) {
        try {
            logger.info("Executing DELETE request to endpoint: {}", endpoint);
            Response response = getRequestSpecification()
                    .when()
                    .delete(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
            
            logger.info("DELETE request completed with status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Error executing DELETE request to {}: {}", endpoint, e.getMessage());
            throw new RuntimeException("Failed to execute DELETE request: " + e.getMessage(), e);
        }
    }
    
    /**
     * Validates the response status code.
     * 
     * @param response The Response object to validate
     * @param expectedStatusCode The expected HTTP status code
     * @return true if status code matches, false otherwise
     */
    public boolean validateStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        boolean isValid = actualStatusCode == expectedStatusCode;
        
        if (isValid) {
            logger.info("Status code validation passed. Expected: {}, Actual: {}", 
                    expectedStatusCode, actualStatusCode);
        } else {
            logger.error("Status code validation failed. Expected: {}, Actual: {}", 
                    expectedStatusCode, actualStatusCode);
        }
        
        return isValid;
    }
    
    /**
     * Validates the response time is within the specified limit.
     * 
     * @param response The Response object to validate
     * @param maxResponseTimeMs Maximum acceptable response time in milliseconds
     * @return true if response time is within limit, false otherwise
     */
    public boolean validateResponseTime(Response response, long maxResponseTimeMs) {
        long actualResponseTime = response.getTime();
        boolean isValid = actualResponseTime <= maxResponseTimeMs;
        
        if (isValid) {
            logger.info("Response time validation passed. Expected: <= {}ms, Actual: {}ms", 
                    maxResponseTimeMs, actualResponseTime);
        } else {
            logger.error("Response time validation failed. Expected: <= {}ms, Actual: {}ms", 
                    maxResponseTimeMs, actualResponseTime);
        }
        
        return isValid;
    }
    
    /**
     * Gets the response time in milliseconds.
     * 
     * @param response The Response object
     * @return Response time in milliseconds
     */
    public long getResponseTime(Response response) {
        return response.getTime();
    }
    
    /**
     * Gets the response status code.
     * 
     * @param response The Response object
     * @return HTTP status code
     */
    public int getStatusCode(Response response) {
        return response.getStatusCode();
    }
}

// Made with Bob
