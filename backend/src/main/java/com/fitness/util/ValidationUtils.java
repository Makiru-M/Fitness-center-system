package com.fitness.util;

import com.fitness.exception.BusinessLogicException;
import java.time.LocalDate;

/**
 * Common sanitization and validation utilities for strings, phone numbers, and input parameters.
 */
public final class ValidationUtils {

    private static final LocalDate MIN_BIRTH_DATE = LocalDate.of(1900, 1, 1);

    private ValidationUtils() {
        // Utility class
    }

    /**
     * Sanitizes a string: returns null if the string is null or blank, otherwise trimmed string.
     *
     * @param value the raw string
     * @return trimmed string or null
     */
    public static String cleanToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    /**
     * Validates whether a phone number matches Ukrainian format +380XXXXXXXXX.
     *
     * @param phone the phone string
     * @return true if valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && phone.trim().matches("^\\+380\\d{9}$");
    }

    /**
     * Validates that a birth date is non-null, not in the future, and not before 1900-01-01.
     *
     * @param birthDate the birth date to validate
     */
    public static void validateBirthDate(LocalDate birthDate) {
        if (birthDate == null) {
            throw new BusinessLogicException("Дата народження є обов'язковою.");
        }
        if (birthDate.isAfter(LocalDate.now())) {
            throw new BusinessLogicException("Дата народження не може бути в майбутньому.");
        }
        if (birthDate.isBefore(MIN_BIRTH_DATE)) {
            throw new BusinessLogicException("Некоректна дата народження (не раніше 01.01.1900).");
        }
    }
}
