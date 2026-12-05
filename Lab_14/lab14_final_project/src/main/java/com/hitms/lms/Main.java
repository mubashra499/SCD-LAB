package com.hitms.lms;

import com.hitms.lms.database.LibraryDatabase;
import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.factory.LibraryItemFactory;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Member;
import com.hitms.lms.observer.Loan;
import com.hitms.lms.service.FineCalculator;
import com.hitms.lms.service.LibraryService;
import java.time.LocalDate;

/**
 * Final demonstration of the Library Management System: add, issue, return and an overdue
 * notification, using the model, service, Singleton, Factory, Observer and fine rules together.
 * Fixed dates are used so that the output is identical on every run.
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
        LibraryDatabase database = LibraryDatabase.getInstance();

        System.out.println("=== 1. Adding items ===");
        LibraryItem[] items = {
            new Book("Clean Code", "B001", "Robert C. Martin", 2),
            LibraryItemFactory.createLibraryItem("dvd", "Inception", "D001"),
            LibraryItemFactory.createLibraryItem("magazine", "Wired", "M001"),
        };
        for (LibraryItem item : items) {
            service.addItem(item);
            database.save(item);
            System.out.println("Added: " + item);
        }
        service.registerMember(new Member("S001", "Ayesha Khan"));
        System.out.println("Registered: " + service.findMemberById("S001").orElseThrow());

        System.out.println();
        System.out.println("=== 2. Issuing and returning ===");
        try {
            System.out.println("Issue Clean Code -> left: " + service.issueBook("Clean Code"));
            System.out.println("Return Clean Code -> now: " + service.returnBook("Clean Code"));
            System.out.println("Issue Inception -> left: " + service.issueBook("Inception"));
            System.out.println("Issue Inception again...");
            service.issueBook("Inception");
        } catch (BookUnavailableException e) {
            System.out.println("Refused: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== 3. Overdue notification ===");
        LibraryItem borrowed = database.find("D001").orElseThrow();
        Loan loan = new Loan(borrowed, "S001", LocalDate.of(2026, 11, 1));
        loan.addObserver((overdueLoan, days) -> System.out.println("[Notice] "
                + overdueLoan.getItem().getTitle() + " (member " + overdueLoan.getMemberId()
                + ") is " + days + " days overdue. Fine: "
                + FineCalculator.calculateFine((int) days)));
        System.out.println("Due date: " + loan.getDueDate());
        loan.notifyOverdue(LocalDate.of(2026, 12, 1));
    }
}
