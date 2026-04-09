package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * TestDataReader class provides utility methods to read and parse JSON test data files.
 * 
 * This class uses Jackson ObjectMapper for JSON parsing and supports reading test data
 * from the src/test/resources/testdata directory.
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
public class TestDataReader {
    
    private static final String TEST_DATA_BASE_PATH = "src/test/resources/testdata/";
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * Private constructor to prevent instantiation.
     * This is a utility class with only static methods.
     */
    private TestDataReader() {
        throw new IllegalStateException("Utility class - cannot be instantiated");
    }
    
    /**
     * Reads a JSON file and returns it as a JsonNode object.
     * 
     * @param fileName the name of the JSON file (without path)
     * @return JsonNode representation of the JSON file
     * @throws RuntimeException if the file cannot be read or parsed
     */
    public static JsonNode readJsonFile(String fileName) {
        String filePath = TEST_DATA_BASE_PATH + fileName;
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new IOException("Test data file not found: " + filePath);
            }
            return objectMapper.readTree(file);
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + filePath);
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }
    
    /**
     * Reads a JSON file from a custom path (not in the default testdata directory).
     * 
     * @param filePath the full path to the JSON file
     * @return JsonNode representation of the JSON file
     * @throws RuntimeException if the file cannot be read or parsed
     */
    public static JsonNode readJsonFileFromPath(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new IOException("Test data file not found: " + filePath);
            }
            return objectMapper.readTree(file);
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + filePath);
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }
    
    /**
     * Gets a value from a JSON file using a JSON path expression.
     * 
     * @param fileName the name of the JSON file
     * @param jsonPath the JSON path to the desired value (e.g., "user.name", "users[0].email")
     * @return the value as a String, or null if not found
     */
    public static String getJsonValue(String fileName, String jsonPath) {
        try {
            JsonNode rootNode = readJsonFile(fileName);
            JsonNode valueNode = navigateJsonPath(rootNode, jsonPath);
            
            if (valueNode == null || valueNode.isNull()) {
                System.err.println("Warning: JSON path '" + jsonPath + "' not found in file: " + fileName);
                return null;
            }
            
            return valueNode.asText();
        } catch (Exception e) {
            System.err.println("Error getting JSON value for path '" + jsonPath + "' from file: " + fileName);
            throw new RuntimeException("Failed to get JSON value", e);
        }
    }
    
    /**
     * Gets a value from a JsonNode using a JSON path expression.
     * 
     * @param rootNode the root JsonNode
     * @param jsonPath the JSON path to the desired value
     * @return the JsonNode at the specified path, or null if not found
     */
    private static JsonNode navigateJsonPath(JsonNode rootNode, String jsonPath) {
        String[] pathParts = jsonPath.split("\\.");
        JsonNode currentNode = rootNode;
        
        for (String part : pathParts) {
            if (currentNode == null) {
                return null;
            }
            
            // Handle array notation like "users[0]"
            if (part.contains("[") && part.contains("]")) {
                String fieldName = part.substring(0, part.indexOf("["));
                int index = Integer.parseInt(part.substring(part.indexOf("[") + 1, part.indexOf("]")));
                
                currentNode = currentNode.get(fieldName);
                if (currentNode != null && currentNode.isArray()) {
                    currentNode = currentNode.get(index);
                } else {
                    return null;
                }
            } else {
                currentNode = currentNode.get(part);
            }
        }
        
        return currentNode;
    }
    
    /**
     * Reads a JSON file and converts it to a Java object of the specified type.
     * 
     * @param <T> the type of the object to return
     * @param fileName the name of the JSON file
     * @param valueType the class of the object to return
     * @return an instance of the specified type populated with data from the JSON file
     * @throws RuntimeException if the file cannot be read or converted
     */
    public static <T> T readJsonFileAsObject(String fileName, Class<T> valueType) {
        String filePath = TEST_DATA_BASE_PATH + fileName;
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new IOException("Test data file not found: " + filePath);
            }
            return objectMapper.readValue(file, valueType);
        } catch (IOException e) {
            System.err.println("Error converting JSON file to object: " + filePath);
            throw new RuntimeException("Failed to convert JSON file to object: " + filePath, e);
        }
    }
    
    /**
     * Reads the entire content of a JSON file as a String.
     * 
     * @param fileName the name of the JSON file
     * @return the file content as a String
     * @throws RuntimeException if the file cannot be read
     */
    public static String readJsonFileAsString(String fileName) {
        String filePath = TEST_DATA_BASE_PATH + fileName;
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e) {
            System.err.println("Error reading JSON file as string: " + filePath);
            throw new RuntimeException("Failed to read JSON file as string: " + filePath, e);
        }
    }
    
    /**
     * Checks if a JSON file exists in the test data directory.
     * 
     * @param fileName the name of the JSON file
     * @return true if the file exists, false otherwise
     */
    public static boolean jsonFileExists(String fileName) {
        String filePath = TEST_DATA_BASE_PATH + fileName;
        return new File(filePath).exists();
    }
}

// Made with Bob
