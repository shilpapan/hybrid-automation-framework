package api.requests;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * User API Request class that handles all user-related API operations.
 * This class extends BaseAPIClient and provides specific methods for interacting
 * with the JSONPlaceholder Users API.
 * 
 * API Documentation: https://jsonplaceholder.typicode.com
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
public class UserAPIRequest extends BaseAPIClient {
    
    private static final Logger logger = LoggerFactory.getLogger(UserAPIRequest.class);
    private static final String BASE_URI = "https://jsonplaceholder.typicode.com";
    private static final String USERS_ENDPOINT = "/users";
    
    /**
     * Constructor that initializes the UserAPIRequest with JSONPlaceholder base URI.
     */
    public UserAPIRequest() {
        super();
        setBaseURI(BASE_URI);
        logger.info("UserAPIRequest initialized with base URI: {}", BASE_URI);
    }
    
    /**
     * Retrieves a specific user by their ID.
     * 
     * @param userId The ID of the user to retrieve
     * @return Response object containing the user data
     * @throws IllegalArgumentException if userId is less than 1
     */
    public Response getUser(int userId) {
        if (userId < 1) {
            logger.error("Invalid user ID: {}. User ID must be greater than 0", userId);
            throw new IllegalArgumentException("User ID must be greater than 0");
        }
        
        String endpoint = USERS_ENDPOINT + "/" + userId;
        logger.info("Fetching user with ID: {}", userId);
        
        try {
            Response response = get(endpoint);
            logger.info("Successfully retrieved user with ID: {}. Status code: {}", 
                    userId, response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to retrieve user with ID: {}. Error: {}", userId, e.getMessage());
            throw new RuntimeException("Failed to get user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Retrieves all users from the API.
     * 
     * @return Response object containing the list of all users
     */
    public Response getAllUsers() {
        logger.info("Fetching all users");
        
        try {
            Response response = get(USERS_ENDPOINT);
            logger.info("Successfully retrieved all users. Status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to retrieve all users. Error: {}", e.getMessage());
            throw new RuntimeException("Failed to get all users: " + e.getMessage(), e);
        }
    }
    
    /**
     * Creates a new user with the provided JSON body.
     * 
     * Example JSON body:
     * {
     *   "name": "John Doe",
     *   "username": "johndoe",
     *   "email": "john.doe@example.com"
     * }
     * 
     * @param body The JSON string containing user data
     * @return Response object containing the created user data
     * @throws IllegalArgumentException if body is null or empty
     */
    public Response createUser(String body) {
        if (body == null || body.trim().isEmpty()) {
            logger.error("Request body cannot be null or empty");
            throw new IllegalArgumentException("Request body cannot be null or empty");
        }
        
        logger.info("Creating new user with provided data");
        
        try {
            Response response = post(USERS_ENDPOINT, body);
            logger.info("Successfully created user. Status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to create user. Error: {}", e.getMessage());
            throw new RuntimeException("Failed to create user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Creates a new user with the provided user object.
     * 
     * @param userObject The user object to be created (will be serialized to JSON)
     * @return Response object containing the created user data
     * @throws IllegalArgumentException if userObject is null
     */
    public Response createUser(Object userObject) {
        if (userObject == null) {
            logger.error("User object cannot be null");
            throw new IllegalArgumentException("User object cannot be null");
        }
        
        logger.info("Creating new user with provided object");
        
        try {
            Response response = post(USERS_ENDPOINT, userObject);
            logger.info("Successfully created user. Status code: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to create user. Error: {}", e.getMessage());
            throw new RuntimeException("Failed to create user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Updates an existing user with the provided JSON body.
     * 
     * Example JSON body:
     * {
     *   "name": "John Doe Updated",
     *   "username": "johndoe_updated",
     *   "email": "john.updated@example.com"
     * }
     * 
     * @param userId The ID of the user to update
     * @param body The JSON string containing updated user data
     * @return Response object containing the updated user data
     * @throws IllegalArgumentException if userId is less than 1 or body is null/empty
     */
    public Response updateUser(int userId, String body) {
        if (userId < 1) {
            logger.error("Invalid user ID: {}. User ID must be greater than 0", userId);
            throw new IllegalArgumentException("User ID must be greater than 0");
        }
        
        if (body == null || body.trim().isEmpty()) {
            logger.error("Request body cannot be null or empty");
            throw new IllegalArgumentException("Request body cannot be null or empty");
        }
        
        String endpoint = USERS_ENDPOINT + "/" + userId;
        logger.info("Updating user with ID: {}", userId);
        
        try {
            Response response = put(endpoint, body);
            logger.info("Successfully updated user with ID: {}. Status code: {}", 
                    userId, response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to update user with ID: {}. Error: {}", userId, e.getMessage());
            throw new RuntimeException("Failed to update user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Updates an existing user with the provided user object.
     * 
     * @param userId The ID of the user to update
     * @param userObject The user object containing updated data (will be serialized to JSON)
     * @return Response object containing the updated user data
     * @throws IllegalArgumentException if userId is less than 1 or userObject is null
     */
    public Response updateUser(int userId, Object userObject) {
        if (userId < 1) {
            logger.error("Invalid user ID: {}. User ID must be greater than 0", userId);
            throw new IllegalArgumentException("User ID must be greater than 0");
        }
        
        if (userObject == null) {
            logger.error("User object cannot be null");
            throw new IllegalArgumentException("User object cannot be null");
        }
        
        String endpoint = USERS_ENDPOINT + "/" + userId;
        logger.info("Updating user with ID: {} using object", userId);
        
        try {
            Response response = put(endpoint, userObject);
            logger.info("Successfully updated user with ID: {}. Status code: {}", 
                    userId, response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to update user with ID: {}. Error: {}", userId, e.getMessage());
            throw new RuntimeException("Failed to update user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Partially updates an existing user with the provided JSON body.
     * Uses PATCH method for partial updates.
     * 
     * Example JSON body:
     * {
     *   "email": "newemail@example.com"
     * }
     * 
     * @param userId The ID of the user to update
     * @param body The JSON string containing fields to update
     * @return Response object containing the updated user data
     * @throws IllegalArgumentException if userId is less than 1 or body is null/empty
     */
    public Response partialUpdateUser(int userId, String body) {
        if (userId < 1) {
            logger.error("Invalid user ID: {}. User ID must be greater than 0", userId);
            throw new IllegalArgumentException("User ID must be greater than 0");
        }
        
        if (body == null || body.trim().isEmpty()) {
            logger.error("Request body cannot be null or empty");
            throw new IllegalArgumentException("Request body cannot be null or empty");
        }
        
        String endpoint = USERS_ENDPOINT + "/" + userId;
        logger.info("Partially updating user with ID: {}", userId);
        
        try {
            Response response = patch(endpoint, body);
            logger.info("Successfully partially updated user with ID: {}. Status code: {}", 
                    userId, response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to partially update user with ID: {}. Error: {}", 
                    userId, e.getMessage());
            throw new RuntimeException("Failed to partially update user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Deletes a user by their ID.
     * 
     * @param userId The ID of the user to delete
     * @return Response object containing the deletion result
     * @throws IllegalArgumentException if userId is less than 1
     */
    public Response deleteUser(int userId) {
        if (userId < 1) {
            logger.error("Invalid user ID: {}. User ID must be greater than 0", userId);
            throw new IllegalArgumentException("User ID must be greater than 0");
        }
        
        String endpoint = USERS_ENDPOINT + "/" + userId;
        logger.info("Deleting user with ID: {}", userId);
        
        try {
            Response response = delete(endpoint);
            logger.info("Successfully deleted user with ID: {}. Status code: {}", 
                    userId, response.getStatusCode());
            return response;
        } catch (Exception e) {
            logger.error("Failed to delete user with ID: {}. Error: {}", userId, e.getMessage());
            throw new RuntimeException("Failed to delete user: " + e.getMessage(), e);
        }
    }
    
    /**
     * Validates that the user response contains the expected user ID.
     * 
     * @param response The Response object to validate
     * @param expectedUserId The expected user ID
     * @return true if the user ID matches, false otherwise
     */
    public boolean validateUserId(Response response, int expectedUserId) {
        try {
            int actualUserId = response.jsonPath().getInt("id");
            boolean isValid = actualUserId == expectedUserId;
            
            if (isValid) {
                logger.info("User ID validation passed. Expected: {}, Actual: {}", 
                        expectedUserId, actualUserId);
            } else {
                logger.error("User ID validation failed. Expected: {}, Actual: {}", 
                        expectedUserId, actualUserId);
            }
            
            return isValid;
        } catch (Exception e) {
            logger.error("Failed to validate user ID: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Validates that the response contains a list of users.
     * 
     * @param response The Response object to validate
     * @return true if response contains a non-empty list, false otherwise
     */
    public boolean validateUsersList(Response response) {
        try {
            int userCount = response.jsonPath().getList("$").size();
            boolean isValid = userCount > 0;
            
            if (isValid) {
                logger.info("Users list validation passed. Found {} users", userCount);
            } else {
                logger.error("Users list validation failed. No users found");
            }
            
            return isValid;
        } catch (Exception e) {
            logger.error("Failed to validate users list: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Gets the user name from the response.
     * 
     * @param response The Response object
     * @return The user name as a String
     */
    public String getUserName(Response response) {
        try {
            return response.jsonPath().getString("name");
        } catch (Exception e) {
            logger.error("Failed to extract user name from response: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * Gets the user email from the response.
     * 
     * @param response The Response object
     * @return The user email as a String
     */
    public String getUserEmail(Response response) {
        try {
            return response.jsonPath().getString("email");
        } catch (Exception e) {
            logger.error("Failed to extract user email from response: {}", e.getMessage());
            return null;
        }
    }
}

// Made with Bob
