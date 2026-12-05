package com.hitms.lms.demo;

/**
 * Task 3, Version A: tightly coupled. {@code addItem} reads and changes a shared static field.
 */
public final class TightCouplingVersionA {

    private static int catalogueCount = 0;

    private TightCouplingVersionA() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Adds an item by changing the shared static counter.
     *
     * @param title the title that is being added
     */
    public static void addItem(String title) {
        catalogueCount++;
        System.out.println("Version A added '" + title + "'. Count is now " + catalogueCount);
    }

    /**
     * Returns the shared counter.
     *
     * @return how many items have been added so far, by anyone
     */
    public static int getCatalogueCount() {
        return catalogueCount;
    }
}
