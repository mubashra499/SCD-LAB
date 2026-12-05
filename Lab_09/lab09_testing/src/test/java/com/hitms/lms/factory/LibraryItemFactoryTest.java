package com.hitms.lms.factory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Magazine;
import org.junit.jupiter.api.Test;

/**
 * Tests for the Factory pattern.
 */
class LibraryItemFactoryTest {

    @Test
    void createsTheRightSubtype() {
        assertTrue(LibraryItemFactory.createLibraryItem("book", "A", "1") instanceof Book);
        assertTrue(LibraryItemFactory.createLibraryItem("dvd", "B", "2") instanceof DVD);
        assertTrue(LibraryItemFactory.createLibraryItem("magazine", "C", "3") instanceof Magazine);
    }

    @Test
    void typeNameIsCaseInsensitiveAndTrimmed() {
        LibraryItem item = LibraryItemFactory.createLibraryItem("  DvD ", "B", "2");
        assertEquals("DVD", item.getItemType());
    }

    @Test
    void unknownTypeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> LibraryItemFactory.createLibraryItem("vinyl", "X", "9"));
    }

    @Test
    void nullTypeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> LibraryItemFactory.createLibraryItem(null, "X", "9"));
    }
}
