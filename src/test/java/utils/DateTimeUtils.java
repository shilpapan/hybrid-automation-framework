package utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 * DateTimeUtils class provides utility methods for date and time operations.
 * 
 * This class uses Java 8 Date/Time API (LocalDateTime, LocalDate, DateTimeFormatter)
 * for modern and thread-safe date/time handling.
 * 
 * @author Hybrid Automation Framework
 * @version 1.0
 */
public class DateTimeUtils {
    
    // Common date/time format patterns
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    public static final String DEFAULT_TIME_FORMAT = "HH:mm:ss";
    public static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String ISO_DATETIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    public static final String US_DATE_FORMAT = "MM/dd/yyyy";
    public static final String TIMESTAMP_FORMAT = "yyyyMMddHHmmss";
    
    /**
     * Private constructor to prevent instantiation.
     * This is a utility class with only static methods.
     */
    private DateTimeUtils() {
        throw new IllegalStateException("Utility class - cannot be instantiated");
    }
    
    /**
     * Gets the current date and time as a LocalDateTime object.
     * 
     * @return current LocalDateTime
     */
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }
    
    /**
     * Gets the current date as a LocalDate object.
     * 
     * @return current LocalDate
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }
    
    /**
     * Gets the current time as a LocalTime object.
     * 
     * @return current LocalTime
     */
    public static LocalTime getCurrentTime() {
        return LocalTime.now();
    }
    
    /**
     * Gets the current date and time as a formatted string using the default format.
     * 
     * @return current date and time as a string (format: yyyy-MM-dd HH:mm:ss)
     */
    public static String getCurrentDateTimeAsString() {
        return getCurrentDateTime().format(DateTimeFormatter.ofPattern(DEFAULT_DATETIME_FORMAT));
    }
    
    /**
     * Gets the current date as a formatted string using the default format.
     * 
     * @return current date as a string (format: yyyy-MM-dd)
     */
    public static String getCurrentDateAsString() {
        return getCurrentDate().format(DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT));
    }
    
    /**
     * Gets the current time as a formatted string using the default format.
     * 
     * @return current time as a string (format: HH:mm:ss)
     */
    public static String getCurrentTimeAsString() {
        return getCurrentTime().format(DateTimeFormatter.ofPattern(DEFAULT_TIME_FORMAT));
    }
    
    /**
     * Gets the current timestamp in the format yyyyMMddHHmmss.
     * Useful for generating unique identifiers.
     * 
     * @return current timestamp as a string
     */
    public static String getCurrentTimestamp() {
        return getCurrentDateTime().format(DateTimeFormatter.ofPattern(TIMESTAMP_FORMAT));
    }
    
    /**
     * Formats a Date object using the specified pattern.
     * 
     * @param date the Date object to format
     * @param pattern the date format pattern (e.g., "yyyy-MM-dd")
     * @return formatted date string
     */
    public static String formatDate(Date date, String pattern) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        LocalDateTime localDateTime = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        return localDateTime.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * Formats a LocalDate object using the specified pattern.
     * 
     * @param date the LocalDate object to format
     * @param pattern the date format pattern (e.g., "yyyy-MM-dd")
     * @return formatted date string
     */
    public static String formatLocalDate(LocalDate date, String pattern) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * Formats a LocalDateTime object using the specified pattern.
     * 
     * @param dateTime the LocalDateTime object to format
     * @param pattern the date/time format pattern (e.g., "yyyy-MM-dd HH:mm:ss")
     * @return formatted date/time string
     */
    public static String formatLocalDateTime(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            throw new IllegalArgumentException("DateTime cannot be null");
        }
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * Adds the specified number of days to the current date.
     * 
     * @param days the number of days to add (can be negative to subtract)
     * @return the resulting date as a LocalDate
     */
    public static LocalDate addDaysToCurrentDate(int days) {
        return getCurrentDate().plusDays(days);
    }
    
    /**
     * Adds the specified number of days to the current date and returns it as a formatted string.
     * 
     * @param days the number of days to add (can be negative to subtract)
     * @return the resulting date as a string (format: yyyy-MM-dd)
     */
    public static String addDaysToCurrentDateAsString(int days) {
        return addDaysToCurrentDate(days).format(DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT));
    }
    
    /**
     * Adds the specified number of days to the given date.
     * 
     * @param date the base date
     * @param days the number of days to add (can be negative to subtract)
     * @return the resulting date as a LocalDate
     */
    public static LocalDate addDaysToDate(LocalDate date, int days) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return date.plusDays(days);
    }
    
    /**
     * Adds the specified number of months to the current date.
     * 
     * @param months the number of months to add (can be negative to subtract)
     * @return the resulting date as a LocalDate
     */
    public static LocalDate addMonthsToCurrentDate(int months) {
        return getCurrentDate().plusMonths(months);
    }
    
    /**
     * Adds the specified number of years to the current date.
     * 
     * @param years the number of years to add (can be negative to subtract)
     * @return the resulting date as a LocalDate
     */
    public static LocalDate addYearsToCurrentDate(int years) {
        return getCurrentDate().plusYears(years);
    }
    
    /**
     * Adds the specified number of hours to the current date/time.
     * 
     * @param hours the number of hours to add (can be negative to subtract)
     * @return the resulting date/time as a LocalDateTime
     */
    public static LocalDateTime addHoursToCurrentDateTime(int hours) {
        return getCurrentDateTime().plusHours(hours);
    }
    
    /**
     * Adds the specified number of minutes to the current date/time.
     * 
     * @param minutes the number of minutes to add (can be negative to subtract)
     * @return the resulting date/time as a LocalDateTime
     */
    public static LocalDateTime addMinutesToCurrentDateTime(int minutes) {
        return getCurrentDateTime().plusMinutes(minutes);
    }
    
    /**
     * Parses a date string using the specified pattern.
     * 
     * @param dateString the date string to parse
     * @param pattern the date format pattern
     * @return the parsed date as a LocalDate
     */
    public static LocalDate parseDate(String dateString, String pattern) {
        if (dateString == null || dateString.trim().isEmpty()) {
            throw new IllegalArgumentException("Date string cannot be null or empty");
        }
        return LocalDate.parse(dateString, DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * Parses a date/time string using the specified pattern.
     * 
     * @param dateTimeString the date/time string to parse
     * @param pattern the date/time format pattern
     * @return the parsed date/time as a LocalDateTime
     */
    public static LocalDateTime parseDateTime(String dateTimeString, String pattern) {
        if (dateTimeString == null || dateTimeString.trim().isEmpty()) {
            throw new IllegalArgumentException("DateTime string cannot be null or empty");
        }
        return LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern(pattern));
    }
    
    /**
     * Calculates the number of days between two dates.
     * 
     * @param startDate the start date
     * @param endDate the end date
     * @return the number of days between the dates
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
    
    /**
     * Checks if a date is in the past.
     * 
     * @param date the date to check
     * @return true if the date is before the current date, false otherwise
     */
    public static boolean isDateInPast(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return date.isBefore(getCurrentDate());
    }
    
    /**
     * Checks if a date is in the future.
     * 
     * @param date the date to check
     * @return true if the date is after the current date, false otherwise
     */
    public static boolean isDateInFuture(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return date.isAfter(getCurrentDate());
    }
    
    /**
     * Gets the first day of the current month.
     * 
     * @return the first day of the current month as a LocalDate
     */
    public static LocalDate getFirstDayOfCurrentMonth() {
        return getCurrentDate().withDayOfMonth(1);
    }
    
    /**
     * Gets the last day of the current month.
     * 
     * @return the last day of the current month as a LocalDate
     */
    public static LocalDate getLastDayOfCurrentMonth() {
        return getCurrentDate().withDayOfMonth(getCurrentDate().lengthOfMonth());
    }
}

// Made with Bob
