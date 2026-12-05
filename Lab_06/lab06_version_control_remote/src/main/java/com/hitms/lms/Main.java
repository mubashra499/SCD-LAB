package com.hitms.lms;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.Member;
import com.hitms.lms.service.LibraryService;

/**
 * Small demo of the Library Management System after the Lab 05 feature branch
 * (findMemberById) was merged. Used for the Lab 06 collaboration exercises.
 */
public final class Main {

    private Main() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        service.addBook(new Book("Clean Code", "Robert C. Martin", 2));
        service.registerMember(new Member("M001", "Ayesha Khan"));

        try {
            System.out.println("Issued, copies left: " + service.issueBook("Clean Code"));
            System.out.println("Issued, copies left: " + service.issueBook("Clean Code"));
            System.out.println("Issued, copies left: " + service.issueBook("Clean Code"));
        } catch (BookUnavailableException e) {
            System.out.println("Could not issue: " + e.getMessage());
        }
        System.out.println("Returned Clean Code, copies now: " + service.returnBook("Clean Code"));
        System.out.println("Lookup M001: " + service.findMemberById("M001").orElseThrow());
        System.out.println("Lookup M999 found? " + service.findMemberById("M999").isPresent());
    }
}
