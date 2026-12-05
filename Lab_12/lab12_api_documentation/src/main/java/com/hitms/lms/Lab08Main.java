package com.hitms.lms;

import com.hitms.lms.database.LibraryDatabase;
import com.hitms.lms.factory.LibraryItemFactory;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.observer.Loan;
import java.time.LocalDate;

/**
 * Runs the Lab 08 tasks and wires Singleton, Factory and Observer together.
 * Fixed dates are used so that the output is the same on every run.
 */
public final class Lab08Main {

    private Lab08Main() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("=== Task 1: Singleton ===");
        LibraryDatabase first = LibraryDatabase.getInstance();
        LibraryDatabase second = LibraryDatabase.getInstance();
        System.out.println("Same object? " + (first == second));
        System.out.println("Instances created: " + LibraryDatabase.getInstancesCreated());

        System.out.println();
        System.out.println("=== Task 2: Factory ===");
        LibraryItem book = LibraryItemFactory.createLibraryItem("book", "Clean Code", "B001");
        LibraryItem dvd = LibraryItemFactory.createLibraryItem("DVD", "Inception", "D001");
        LibraryItem magazine = LibraryItemFactory.createLibraryItem("magazine", "Wired", "M001");
        System.out.println(book.getItemType() + " created: " + book.getTitle());
        System.out.println(dvd.getItemType() + " created: " + dvd.getTitle());
        System.out.println(magazine.getItemType() + " created: " + magazine.getTitle());
        try {
            LibraryItemFactory.createLibraryItem("vinyl", "Abbey Road", "V001");
        } catch (IllegalArgumentException e) {
            System.out.println("Factory refused: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Task 3: Observer, wired together with Singleton and Factory ===");
        first.save(book);
        first.save(dvd);
        first.save(magazine);
        System.out.println("Items in the shared database: " + second.count());

        LibraryItem borrowed = second.find("D001").orElseThrow();
        Loan loan = new Loan(borrowed, "M001", LocalDate.of(2026, 11, 1));
        System.out.println("Due date of the DVD loan: " + loan.getDueDate());

        loan.addObserver((overdueLoan, days) -> System.out.println("[Email] Member "
                + overdueLoan.getMemberId() + ": '" + overdueLoan.getItem().getTitle()
                + "' is " + days + " days overdue."));
        loan.addObserver((overdueLoan, days) -> System.out.println("[Librarian dashboard] "
                + overdueLoan.getItem().getItemId() + " overdue by " + days + " days."));

        System.out.println("Checking on " + LocalDate.of(2026, 11, 5) + ": "
                + loan.notifyOverdue(LocalDate.of(2026, 11, 5)) + " observers notified");
        System.out.println("Checking on " + LocalDate.of(2026, 12, 1) + ":");
        int notified = loan.notifyOverdue(LocalDate.of(2026, 12, 1));
        System.out.println(notified + " observers notified");
    }
}
