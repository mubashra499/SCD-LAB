package com.hitms.lms;

import com.hitms.lms.demo.BookIssuer;
import com.hitms.lms.demo.BuggyMaxFinder;
import com.hitms.lms.demo.ExceptionBasics;
import com.hitms.lms.demo.MaxFinder;
import com.hitms.lms.demo.ProgressTask;
import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.service.LibraryService;
import java.io.IOException;

/**
 * Runs every Lab 04 task.
 */
public final class Lab04Main {

    private Lab04Main() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("=== Task 1: Basic exception handling ===");
        ExceptionBasics.safeDivide(10, 2);
        ExceptionBasics.safeDivide(10, 0);
        ExceptionBasics.parseCopyCount("abc");

        System.out.println();
        System.out.println("=== Task 2: Custom checked exception ===");
        try {
            int left = BookIssuer.issueBook(3, "Clean Code");
            System.out.println("Issued 'Clean Code'. Copies left: " + left);
            BookIssuer.issueBook(0, "Refactoring");
            System.out.println("This line is never reached.");
        } catch (BookUnavailableException e) {
            System.out.println("Could not issue: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Task 2 (LMS version): LibraryService.issueBook ===");
        LibraryService service = new LibraryService();
        service.addBook(new Book("Clean Code", "Robert C. Martin", 1));
        try {
            System.out.println("Copies left: " + service.issueBook("Clean Code"));
            System.out.println("Copies left: " + service.issueBook("Clean Code"));
        } catch (BookUnavailableException e) {
            System.out.println("Could not issue: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Task 3: Debugging practice ===");
        int[] numbers = {-5, -2, -9};
        System.out.println("Buggy findMax({-5, -2, -9}) = " + BuggyMaxFinder.findMax(numbers));
        System.out.println("Fixed findMax({-5, -2, -9}) = " + MaxFinder.findMax(numbers));

        System.out.println();
        System.out.println("=== Task 4: Logging instead of println ===");
        try {
            ProgressTask.configureLogging("app.log");
            ProgressTask.run();
            System.out.println("Progress messages were written to app.log");
        } catch (IOException e) {
            System.out.println("Could not open the log file: " + e.getMessage());
        } finally {
            ProgressTask.closeLogging();
        }
    }
}
