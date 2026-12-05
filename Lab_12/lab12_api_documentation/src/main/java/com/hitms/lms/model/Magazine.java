package com.hitms.lms.model;

/**
 * A magazine. Magazines may be borrowed for three days only.
 */
public class Magazine extends LibraryItem {

    private static final int LOAN_PERIOD_DAYS = 3;

    /**
     * Creates a magazine with one copy.
     *
     * @param title the magazine title
     * @param itemId the unique item id
     */
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Creates a magazine with several copies.
     *
     * @param title the magazine title
     * @param itemId the unique item id
     * @param copies how many copies the library owns
     */
    public Magazine(String title, String itemId, int copies) {
        super(title, itemId, copies);
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }
}
