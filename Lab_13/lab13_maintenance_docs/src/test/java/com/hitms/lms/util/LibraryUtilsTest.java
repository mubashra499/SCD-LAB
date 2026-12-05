package com.hitms.lms.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/**
 * Tests for LibraryUtils. Both methods are pure functions, so no set-up is needed.
 */
class LibraryUtilsTest {

    @Test
    void formatTitleCapitalisesEveryWord() {
        assertEquals("The Great Gatsby", LibraryUtils.formatTitle("  the GREAT gatsby "));
    }

    @Test
    void formatTitleRejectsBlankText() {
        assertThrows(IllegalArgumentException.class, () -> LibraryUtils.formatTitle("   "));
    }

    @Test
    void daysBetweenCountsWholeDays() {
        assertEquals(30, LibraryUtils.daysBetween(LocalDate.of(2026, 11, 1), LocalDate.of(2026, 12, 1)));
    }

    @Test
    void daysBetweenIsNegativeWhenDatesAreReversed() {
        assertEquals(-1, LibraryUtils.daysBetween(LocalDate.of(2026, 12, 2), LocalDate.of(2026, 12, 1)));
    }

    @Test
    void daysBetweenSameDayIsZero() {
        LocalDate day = LocalDate.of(2026, 12, 1);
        assertEquals(0, LibraryUtils.daysBetween(day, day));
    }
}
