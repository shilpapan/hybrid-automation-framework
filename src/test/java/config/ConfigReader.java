package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * ConfigReader class implements Singleton pattern to read configuration properties
 * from the config.properties file.
 * 
 * This class provides thread-safe access to configuration properties and handles
 * missing files or properties gracefully.
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
public class ConfigReader {
    
    private static ConfigReader instance;
    private Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";
    
    /**
     * Private constructor to implement Singleton pattern.
     * Loads properties from the config.properties file.
     * 
     * @throws RuntimeException if the config file cannot be loaded
     */
    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }
    
    /**
     * Gets the singleton instance of ConfigReader.
     * Thread-safe implementation using double-checked locking.
     * 
     * @return ConfigReader singleton instance
     */
    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }
    
    /**
     * Loads properties from the config.properties file.
     * 
     * @throws RuntimeException if the config file is not found or cannot be read
     */
    private void loadProperties() {
        try (InputStream input = new FileInputStream(CONFIG_FILE_PATH)) {
            properties.load(input);
            System.out.println("Configuration properties loaded successfully from: " + CONFIG_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error loading config file from: " + CONFIG_FILE_PATH);
            throw new RuntimeException("Failed to load configuration file: " + CONFIG_FILE_PATH, e);
        }
    }
    
    /**
     * Gets the property value for the specified key.
     * 
     * @param key the property key
     * @return the property value, or null if the key is not found
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.err.println("Warning: Property '" + key + "' not found in config file");
        }
        return value;
    }
    
    /**
     * Gets the property value for the specified key, or returns the default value
     * if the key is not found.
     * 
     * @param key the property key
     * @param defaultValue the default value to return if the key is not found
     * @return the property value, or the default value if the key is not found
     */
    public String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.out.println("Property '" + key + "' not found. Using default value: " + defaultValue);
            return defaultValue;
        }
        return value;
    }
    
    /**
     * Gets a property value as a boolean.
     * 
     * @param key the property key
     * @return true if the property value is "true" (case-insensitive), false otherwise
     */
    public boolean getBooleanProperty(String key) {
        String value = getProperty(key);
        return value != null && Boolean.parseBoolean(value);
    }
    
    /**
     * Gets a property value as an integer.
     * 
     * @param key the property key
     * @param defaultValue the default value to return if the key is not found or cannot be parsed
     * @return the property value as an integer, or the default value
     */
    public int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        if (value != null) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.err.println("Warning: Property '" + key + "' value '" + value + "' is not a valid integer. Using default: " + defaultValue);
            }
        }
        return defaultValue;
    }
    
    /**
     * Reloads the properties from the config file.
     * Useful when properties are updated at runtime.
     */
    public void reloadProperties() {
        loadProperties();
    }
}

// Made with Bob
