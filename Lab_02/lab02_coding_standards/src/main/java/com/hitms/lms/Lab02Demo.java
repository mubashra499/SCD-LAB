package com.hitms.lms;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.Member;
import com.hitms.lms.util.LateFeeCalculator;
import com.hitms.lms.util.PriceUtils;

/**
 * Demonstrates every Lab 02 task: naming, Javadoc, Checkstyle-clean helpers,
 * and the Book and Member classes of the LMS.
 */
public final class Lab02Demo {

    private Lab02Demo() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("=== Task 1: Naming convention refactor ===");
        double fee = LateFeeCalculator.calculateLateFee(4, 25.0);
        System.out.println("Late fee for 4 days at Rs. 25.00/day = " + PriceUtils.formatPrice(fee));

        System.out.println();
        System.out.println("=== Tasks 2 and 3: documented, Checkstyle-clean PriceUtils ===");
        double discounted = PriceUtils.applyDiscount(1000.0, 10.0);
        double withTax = PriceUtils.addTax(discounted, PriceUtils.SAMPLE_TAX_RATE);
        System.out.println("After 10% discount: " + PriceUtils.formatPrice(discounted));
        System.out.println("After adding tax:   " + PriceUtils.formatPrice(withTax));

        System.out.println();
        System.out.println("=== LMS: Book and Member classes ===");
        Book book = new Book("Clean Code", "Robert C. Martin", 2);
        Member member = new Member("M001", "Ayesha Khan");
        System.out.println(book);
        System.out.println(member);
        book.issueCopy();
        System.out.println("After issuing one copy: " + book);
    }
}
