package com.hitms.lms.model;

/**
 * A book held in the library catalogue.
 *
 * <p>A book knows its title, its author and how many copies are on the shelf.
 */
public class Book {

    private final String title;
    private final String author;
    private int availableCopies;

    /**
     * Creates a book.
     *
     * @param title the book title, must not be blank
     * @param author the author's name
     * @param availableCopies copies currently on the shelf, zero or more
     */
    public Book(String title, String author, int availableCopies) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        if (availableCopies < 0) {
            throw new IllegalArgumentException("Copies must not be negative");
        }
        this.title = title;
        this.author = author;
        this.availableCopies = availableCopies;
    }

    /**
     * Returns the title of the book.
     *
     * @return the book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the author of the book.
     *
     * @return the author's name
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns how many copies can still be borrowed.
     *
     * @return the number of available copies
     */
    public int getAvailableCopies() {
        return availableCopies;
    }

    /**
     * Takes one copy off the shelf.
     *
     * @throws IllegalStateException if no copy is available
     */
    public void issueCopy() {
        if (availableCopies == 0) {
            throw new IllegalStateException("No copies left to issue");
        }
        availableCopies--;
    }

    /**
     * Puts one copy back on the shelf.
     */
    public void returnCopy() {
        availableCopies++;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + availableCopies + " available)";
    }
}
