package com.hitms.lms.model;

/**
 * A DVD. DVDs may be borrowed for one week.
 */
public class DVD extends LibraryItem {

    private static final int LOAN_PERIOD_DAYS = 7;

    /**
     * Creates a DVD with one copy.
     *
     * @param title the film title
     * @param itemId the unique item id
     */
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Creates a DVD with several copies.
     *
     * @param title the film title
     * @param itemId the unique item id
     * @param copies how many copies the library owns
     */
    public DVD(String title, String itemId, int copies) {
        super(title, itemId, copies);
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }
}
