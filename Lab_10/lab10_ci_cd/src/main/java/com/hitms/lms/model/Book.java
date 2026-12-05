package com.hitms.lms.model;

/**
 * A printed book. Books may be borrowed for three weeks.
 */
public class Book extends LibraryItem {

    private static final int LOAN_PERIOD_DAYS = 21;

    private final String author;

    /**
     * Creates a book with one copy and an unknown author.
     *
     * @param title the book title
     * @param itemId the unique item id
     */
    public Book(String title, String itemId) {
        super(title, itemId); // reuse the superclass constructor
        this.author = "Unknown";
    }

    /**
     * Creates a book with an author and several copies.
     *
     * @param title the book title
     * @param itemId the unique item id
     * @param author the author's name
     * @param copies how many copies the library owns
     */
    public Book(String title, String itemId, String author, int copies) {
        super(title, itemId, copies);
        this.author = author;
    }

    /**
     * Returns the author.
     *
     * @return the author's name
     */
    public String getAuthor() {
        return author;
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }
}
