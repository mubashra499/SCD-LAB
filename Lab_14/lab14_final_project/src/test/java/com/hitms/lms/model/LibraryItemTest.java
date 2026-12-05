package com.hitms.lms.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Tests for the LibraryItem hierarchy (inheritance, polymorphism, validation).
 */
class LibraryItemTest {

    @Test
    void loanPeriodDependsOnTheRealType() {
        List<LibraryItem> items = List.of(
                new Book("Clean Code", "B001"),
                new DVD("Inception", "D001"),
                new Magazine("Wired", "M001"));
        assertEquals(21, items.get(0).getLoanPeriodDays());
        assertEquals(7, items.get(1).getLoanPeriodDays());
        assertEquals(3, items.get(2).getLoanPeriodDays());
    }

    @Test
    void libraryItemIsAbstract() {
        assertTrue(Modifier.isAbstract(LibraryItem.class.getModifiers()));
    }

    @Test
    void itemTypeIsTheSubclassName() {
        assertEquals("DVD", new DVD("Inception", "D001").getItemType());
    }

    @Test
    void blankTitleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Book("  ", "B001"));
    }

    @Test
    void zeroCopiesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new DVD("Inception", "D001", 0));
    }

    @Test
    void issueCopyOnEmptyShelfThrows() {
        Magazine magazine = new Magazine("Wired", "M001");
        magazine.issueCopy();
        assertThrows(IllegalStateException.class, magazine::issueCopy);
    }
}
