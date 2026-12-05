package com.hitms.lms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.Member;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Lab 09 Tasks 1 and 2: unit tests and edge-case tests for LibraryService.
 */
class LibraryServiceTest {

    private LibraryService service;

    @BeforeEach
    void setUp() {
        // A fresh service before every test keeps the tests independent.
        service = new LibraryService();
        service.addBook(new Book("Clean Code", "B001", "Robert C. Martin", 3));
    }

    // ---------- Task 1: normal behaviour ----------

    @Test
    void addBookIncreasesCatalogueSize() {
        assertEquals(1, service.getItemCount());
        service.addBook(new Book("Refactoring", "B002", "Martin Fowler", 1));
        assertEquals(2, service.getItemCount());
    }

    @Test
    void findItemByTitleIgnoresCase() {
        assertTrue(service.findItemByTitle("CLEAN code").isPresent());
    }

    @Test
    void issueBookReducesAvailableCopies() throws BookUnavailableException {
        assertEquals(2, service.issueBook("Clean Code"));
        assertEquals(1, service.issueBook("Clean Code"));
    }

    @Test
    void returnBookIncreasesAvailableCopies() throws BookUnavailableException {
        service.issueBook("Clean Code");
        assertEquals(3, service.returnBook("Clean Code"));
    }

    @Test
    void issueLastCopyLeavesZeroAvailable() throws BookUnavailableException {
        service.addItem(new DVD("Inception", "D001"));
        assertEquals(0, service.issueBook("Inception"));
    }

    @Test
    void serviceWorksWithAnyItemType() throws BookUnavailableException {
        service.addItem(new DVD("Inception", "D001", 2));
        assertEquals(1, service.issueBook("Inception"));
    }

    @Test
    void registerMemberAndFindById() {
        service.registerMember(new Member("M001", "Ayesha Khan"));
        assertEquals(1, service.getMemberCount());
        assertEquals("Ayesha Khan", service.findMemberById("M001").orElseThrow().getName());
    }

    // ---------- Task 2: edge cases ----------

    @Test
    void issueBookWithZeroCopiesThrowsBookUnavailableException() throws BookUnavailableException {
        service.issueBook("Clean Code");
        service.issueBook("Clean Code");
        service.issueBook("Clean Code");
        BookUnavailableException ex = assertThrows(BookUnavailableException.class,
                () -> service.issueBook("Clean Code"));
        assertTrue(ex.getMessage().contains("No copies"));
    }

    @Test
    void issueBookThatDoesNotExistThrowsBookUnavailableException() {
        BookUnavailableException ex = assertThrows(BookUnavailableException.class,
                () -> service.issueBook("Not A Real Book"));
        assertTrue(ex.getMessage().contains("not in the catalogue"));
    }

    @Test
    void failedIssueDoesNotChangeCopyCount() throws BookUnavailableException {
        assertThrows(BookUnavailableException.class, () -> service.issueBook("Missing"));
        assertEquals(2, service.issueBook("Clean Code"));
    }

    @Test
    void returnBookThatDoesNotExistThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> service.returnBook("Missing"));
    }

    @Test
    void returnBookWhenAllCopiesAreOnShelfThrowsIllegalStateException() {
        assertThrows(IllegalStateException.class, () -> service.returnBook("Clean Code"));
    }

    @Test
    void addingSameTitleTwiceIsRejectedEvenWithDifferentCase() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addBook(new Book("CLEAN CODE", "B999")));
    }

    @Test
    void addNullItemIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.addItem(null));
    }

    @Test
    void duplicateMemberIdIsRejected() {
        service.registerMember(new Member("M001", "Ayesha Khan"));
        assertThrows(IllegalArgumentException.class,
                () -> service.registerMember(new Member("M001", "Someone Else")));
    }

    @Test
    void unknownMemberIdGivesEmptyResult() {
        assertFalse(service.findMemberById("M404").isPresent());
    }
}
