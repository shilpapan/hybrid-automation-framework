package utils;

import java.security.SecureRandom;
import java.util.Random;

/**
 * StringUtils class provides utility methods for string operations.
 * 
 * This class includes methods for generating random strings, emails, numbers,
 * and other string manipulation utilities commonly used in test automation.
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
public class StringUtils {
    
    private static final String ALPHANUMERIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final String ALPHABETIC_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String NUMERIC_CHARS = "0123456789";
    private static final String SPECIAL_CHARS = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    private static final Random random = new SecureRandom();
    
    /**
     * Private constructor to prevent instantiation.
     * This is a utility class with only static methods.
     */
    private StringUtils() {
        throw new IllegalStateException("Utility class - cannot be instantiated");
    }
    
    /**
     * Generates a random alphanumeric string of the specified length.
     * 
     * @param length the length of the string to generate
     * @return a random alphanumeric string
     * @throws IllegalArgumentException if length is less than 1
     */
    public static String generateRandomString(int length) {
        if (length < 1) {
            throw new IllegalArgumentException("Length must be at least 1");
        }
        
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(ALPHANUMERIC_CHARS.length());
            sb.append(ALPHANUMERIC_CHARS.charAt(index));
        }
        return sb.toString();
    }
    
    /**
     * Generates a random alphabetic string of the specified length.
     * 
     * @param length the length of the string to generate
     * @return a random alphabetic string
     * @throws IllegalArgumentException if length is less than 1
     */
    public static String generateRandomAlphabeticString(int length) {
        if (length < 1) {
            throw new IllegalArgumentException("Length must be at least 1");
        }
        
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(ALPHABETIC_CHARS.length());
            sb.append(ALPHABETIC_CHARS.charAt(index));
        }
        return sb.toString();
    }
    
    /**
     * Generates a random email address with the specified username length.
     * Format: randomstring@testdomain.com
     * 
     * @param usernameLength the length of the username part
     * @return a random email address
     */
    public static String generateRandomEmail(int usernameLength) {
        String username = generateRandomString(usernameLength).toLowerCase();
        return username + "@testdomain.com";
    }
    
    /**
     * Generates a random email address with default username length of 10 characters.
     * Format: randomstring@testdomain.com
     * 
     * @return a random email address
     */
    public static String generateRandomEmail() {
        return generateRandomEmail(10);
    }
    
    /**
     * Generates a random email address with a custom domain.
     * 
     * @param usernameLength the length of the username part
     * @param domain the email domain (e.g., "example.com")
     * @return a random email address
     */
    public static String generateRandomEmailWithDomain(int usernameLength, String domain) {
        if (domain == null || domain.trim().isEmpty()) {
            throw new IllegalArgumentException("Domain cannot be null or empty");
        }
        String username = generateRandomString(usernameLength).toLowerCase();
        return username + "@" + domain;
    }
    
    /**
     * Generates a random numeric string of the specified number of digits.
     * 
     * @param digits the number of digits to generate
     * @return a random numeric string
     * @throws IllegalArgumentException if digits is less than 1
     */
    public static String generateRandomNumber(int digits) {
        if (digits < 1) {
            throw new IllegalArgumentException("Digits must be at least 1");
        }
        
        StringBuilder sb = new StringBuilder(digits);
        for (int i = 0; i < digits; i++) {
            int index = random.nextInt(NUMERIC_CHARS.length());
            sb.append(NUMERIC_CHARS.charAt(index));
        }
        return sb.toString();
    }
    
    /**
     * Generates a random integer within the specified range (inclusive).
     * 
     * @param min the minimum value (inclusive)
     * @param max the maximum value (inclusive)
     * @return a random integer between min and max
     * @throws IllegalArgumentException if min is greater than max
     */
    public static int generateRandomInteger(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Min value cannot be greater than max value");
        }
        return random.nextInt((max - min) + 1) + min;
    }
    
    /**
     * Generates a random phone number in the format XXX-XXX-XXXX.
     * 
     * @return a random phone number
     */
    public static String generateRandomPhoneNumber() {
        return generateRandomNumber(3) + "-" + generateRandomNumber(3) + "-" + generateRandomNumber(4);
    }
    
    /**
     * Generates a random password with the specified length containing
     * alphanumeric characters and special characters.
     * 
     * @param length the length of the password
     * @return a random password
     * @throws IllegalArgumentException if length is less than 8
     */
    public static String generateRandomPassword(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("Password length must be at least 8 characters");
        }
        
        String allChars = ALPHANUMERIC_CHARS + SPECIAL_CHARS;
        StringBuilder password = new StringBuilder(length);
        
        // Ensure at least one character from each category
        password.append(ALPHABETIC_CHARS.charAt(random.nextInt(ALPHABETIC_CHARS.length())));
        password.append(NUMERIC_CHARS.charAt(random.nextInt(NUMERIC_CHARS.length())));
        password.append(SPECIAL_CHARS.charAt(random.nextInt(SPECIAL_CHARS.length())));
        
        // Fill the rest randomly
        for (int i = 3; i < length; i++) {
            password.append(allChars.charAt(random.nextInt(allChars.length())));
        }
        
        // Shuffle the password
        return shuffleString(password.toString());
    }
    
    /**
     * Shuffles the characters in a string randomly.
     * 
     * @param input the string to shuffle
     * @return the shuffled string
     */
    private static String shuffleString(String input) {
        char[] characters = input.toCharArray();
        for (int i = characters.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = characters[i];
            characters[i] = characters[j];
            characters[j] = temp;
        }
        return new String(characters);
    }
    
    /**
     * Checks if a string is null or empty (after trimming whitespace).
     * 
     * @param str the string to check
     * @return true if the string is null or empty, false otherwise
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Checks if a string is not null and not empty (after trimming whitespace).
     * 
     * @param str the string to check
     * @return true if the string is not null and not empty, false otherwise
     */
    public static boolean isNotNullOrEmpty(String str) {
        return !isNullOrEmpty(str);
    }
    
    /**
     * Capitalizes the first letter of a string.
     * 
     * @param str the string to capitalize
     * @return the string with the first letter capitalized
     */
    public static String capitalizeFirstLetter(String str) {
        if (isNullOrEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
    
    /**
     * Converts a string to title case (first letter of each word capitalized).
     * 
     * @param str the string to convert
     * @return the string in title case
     */
    public static String toTitleCase(String str) {
        if (isNullOrEmpty(str)) {
            return str;
        }
        
        String[] words = str.split("\\s+");
        StringBuilder titleCase = new StringBuilder();
        
        for (String word : words) {
            if (!word.isEmpty()) {
                titleCase.append(capitalizeFirstLetter(word.toLowerCase())).append(" ");
            }
        }
        
        return titleCase.toString().trim();
    }
    
    /**
     * Removes all whitespace from a string.
     * 
     * @param str the string to process
     * @return the string with all whitespace removed
     */
    public static String removeWhitespace(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("\\s+", "");
    }
    
    /**
     * Truncates a string to the specified length and adds ellipsis if truncated.
     * 
     * @param str the string to truncate
     * @param maxLength the maximum length
     * @return the truncated string
     */
    public static String truncate(String str, int maxLength) {
        if (str == null || str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
    
    /**
     * Repeats a string the specified number of times.
     * 
     * @param str the string to repeat
     * @param times the number of times to repeat
     * @return the repeated string
     */
    public static String repeat(String str, int times) {
        if (str == null || times < 1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() * times);
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    /**
     * Generates a random username with the specified length.
     * Format: user_randomstring
     * 
     * @param length the length of the random part
     * @return a random username
     */
    public static String generateRandomUsername(int length) {
        return "user_" + generateRandomString(length).toLowerCase();
    }
    
    /**
     * Generates a random username with default length of 8 characters.
     * 
     * @return a random username
     */
    public static String generateRandomUsername() {
        return generateRandomUsername(8);
    }
    
    /**
     * Masks a string by replacing characters with asterisks, leaving only
     * the specified number of characters visible at the start and end.
     * 
     * @param str the string to mask
     * @param visibleChars the number of characters to leave visible at each end
     * @return the masked string
     */
    public static String maskString(String str, int visibleChars) {
        if (isNullOrEmpty(str) || str.length() <= visibleChars * 2) {
            return str;
        }
        
        String start = str.substring(0, visibleChars);
        String end = str.substring(str.length() - visibleChars);
        int maskedLength = str.length() - (visibleChars * 2);
        
        return start + repeat("*", maskedLength) + end;
    }
}

// Made with Bob
