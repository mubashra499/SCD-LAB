package com.hitms.lms;

import com.hitms.lms.demo.LooseCouplingVersionB;
import com.hitms.lms.demo.ScoreReport;
import com.hitms.lms.demo.TightCouplingVersionA;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.Member;
import com.hitms.lms.service.LibraryService;
import com.hitms.lms.util.LibraryUtils;
import java.time.LocalDate;
import java.util.List;

/**
 * Runs every Lab 03 task. It imports classes from the model, service, util and demo packages.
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
        System.out.println("=== Task 1: Method decomposition ===");
        ScoreReport.printReport(new int[] {80, 90, 70, 100});

        System.out.println();
        System.out.println("=== Task 2: LibraryUtils called from Main ===");
        System.out.println("formatTitle: " + LibraryUtils.formatTitle("  the great gatsby "));
        LocalDate borrowed = LocalDate.of(2026, 11, 1);
        LocalDate returned = LocalDate.of(2026, 12, 1);
        System.out.println("daysBetween: " + LibraryUtils.daysBetween(borrowed, returned));

        System.out.println();
        System.out.println("=== Task 3: Coupling - Version A vs Version B ===");
        TightCouplingVersionA.addItem("Clean Code");
        List<String> original = List.of("Clean Code");
        List<String> updated = LooseCouplingVersionB.addItem(original, "Refactoring");
        System.out.println("Version B original: " + original);
        System.out.println("Version B updated:  " + updated);

        System.out.println();
        System.out.println("=== LMS packages working together (model + service + util) ===");
        LibraryService service = new LibraryService();
        String title = LibraryUtils.formatTitle("the pragmatic programmer");
        service.addBook(new Book(title, "Hunt & Thomas", 3));
        service.registerMember(new Member("M001", "Ayesha Khan"));
        System.out.println("Books in catalogue: " + service.getBookCount());
        System.out.println("Members registered: " + service.getMemberCount());
        System.out.println(service.findBookByTitle("THE PRAGMATIC PROGRAMMER").orElseThrow());
    }
}
