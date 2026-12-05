package com.hitms.lms;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Magazine;
import com.hitms.lms.service.LibraryService;
import java.util.ArrayList;
import java.util.List;

/**
 * Runs the Lab 07 tasks: the LibraryItem hierarchy and polymorphism.
 */
public final class Lab07Main {

    private Lab07Main() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("=== Task 1: class hierarchy (abstract LibraryItem) ===");
        Book book = new Book("Clean Code", "B001", "Robert C. Martin", 3);
        DVD dvd = new DVD("Inception", "D001");
        Magazine magazine = new Magazine("National Geographic", "M001");
        System.out.println(book);
        System.out.println(dvd);
        System.out.println(magazine);

        System.out.println();
        System.out.println("=== Task 2: polymorphism with List<LibraryItem> ===");
        List<LibraryItem> items = new ArrayList<>();
        items.add(book);
        items.add(dvd);
        items.add(magazine);
        int totalDays = 0;
        for (LibraryItem item : items) {
            // The same call runs a different method depending on the real type of the object.
            System.out.println(item.getItemType() + " '" + item.getTitle()
                    + "' loan period: " + item.getLoanPeriodDays() + " days");
            totalDays += item.getLoanPeriodDays();
        }
        System.out.println("Sum of loan periods: " + totalDays + " days");
        // LibraryItem broken = new LibraryItem("x", "1");  // compile-time error: abstract

        System.out.println();
        System.out.println("=== LibraryService treats every subtype the same way ===");
        LibraryService service = new LibraryService();
        items.forEach(service::addItem);
        try {
            System.out.println("Issued DVD, copies left: " + service.issueBook("Inception"));
            System.out.println("Issued DVD, copies left: " + service.issueBook("Inception"));
        } catch (BookUnavailableException e) {
            System.out.println("Could not issue: " + e.getMessage());
        }
        System.out.println("Items in catalogue: " + service.getItemCount());
    }
}
