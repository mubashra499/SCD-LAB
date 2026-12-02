package com.hitms.lms.database;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.hitms.lms.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the Singleton pattern.
 */
class LibraryDatabaseTest {

    @BeforeEach
    void clearSharedState() {
        // The singleton is shared by all tests, so empty it before each one.
        LibraryDatabase.getInstance().clear();
    }

    @Test
    void getInstanceAlwaysReturnsTheSameObject() {
        assertSame(LibraryDatabase.getInstance(), LibraryDatabase.getInstance());
        assertEquals(1, LibraryDatabase.getInstancesCreated());
    }

    @Test
    void savedItemCanBeFoundByIdFromAnyReference() {
        LibraryDatabase.getInstance().save(new Book("Clean Code", "B001"));
        assertEquals("Clean Code",
                LibraryDatabase.getInstance().find("B001").orElseThrow().getTitle());
        assertEquals(1, LibraryDatabase.getInstance().count());
    }

    @Test
    void unknownIdIsNotFound() {
        assertFalse(LibraryDatabase.getInstance().find("nope").isPresent());
    }

    @Test
    void savingNullIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> LibraryDatabase.getInstance().save(null));
    }
}
