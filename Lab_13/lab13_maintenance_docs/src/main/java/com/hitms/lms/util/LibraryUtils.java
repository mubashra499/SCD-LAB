package com.hitms.lms.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Reusable helper methods for the Library Management System (Task 2: a custom module).
 */
public final class LibraryUtils {

    private LibraryUtils() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Formats a book title in Title Case.
     * For example, "the great gatsby" becomes "The Great Gatsby".
     *
     * @param title the raw title text
     * @return the title with surrounding spaces removed and every word capitalised
     * @throws IllegalArgumentException if the title is null or blank
     */
    public static String formatTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        StringBuilder result = new StringBuilder();
        for (String word : title.trim().split("\\s+")) {
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(Character.toUpperCase(word.charAt(0)));
            result.append(word.substring(1).toLowerCase());
        }
        return result.toString();
    }

    /**
     * Counts the whole days from one date to another.
     *
     * @param date1 the start date
     * @param date2 the end date
     * @return the number of days from {@code date1} to {@code date2},
     *         negative if {@code date2} is earlier
     */
    public static long daysBetween(LocalDate date1, LocalDate date2) {
        return ChronoUnit.DAYS.between(date1, date2);
    }
}
