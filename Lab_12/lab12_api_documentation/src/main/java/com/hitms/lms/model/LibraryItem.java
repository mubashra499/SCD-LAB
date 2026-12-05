package com.hitms.lms.model;

/**
 * Abstract superclass of everything the library can lend (Task 1).
 *
 * <p>The class holds what all items share (title, id, copies) and declares the abstract
 * method {@link #getLoanPeriodDays()}, which every concrete subclass must implement.
 * Because the class is abstract, {@code new LibraryItem(...)} does not compile.
 */
public abstract class LibraryItem {

    private final String title;
    private final String itemId;
    private final int totalCopies;
    private int availableCopies;

    /**
     * Creates an item with a single copy.
     *
     * @param title the title, must not be blank
     * @param itemId the unique item id, must not be blank
     */
    protected LibraryItem(String title, String itemId) {
        this(title, itemId, 1);
    }

    /**
     * Creates an item with the given number of copies.
     *
     * @param title the title, must not be blank
     * @param itemId the unique item id, must not be blank
     * @param copies how many copies the library owns, at least 1
     * @throws IllegalArgumentException if the title or id is blank or copies is below 1
     */
    protected LibraryItem(String title, String itemId, int copies) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Item id must not be blank");
        }
        if (copies < 1) {
            throw new IllegalArgumentException("An item needs at least one copy");
        }
        this.title = title;
        this.itemId = itemId;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    /**
     * Returns how many days this kind of item may be borrowed. Each subclass decides.
     *
     * @return the loan period in days, always positive
     */
    public abstract int getLoanPeriodDays();

    /**
     * Returns the name of the item type, for example "Book".
     *
     * @return the simple class name of the concrete subclass
     */
    public String getItemType() {
        return getClass().getSimpleName();
    }

    /**
     * Returns the title.
     *
     * @return the item title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the item id.
     *
     * @return the unique item id
     */
    public String getItemId() {
        return itemId;
    }

    /**
     * Returns how many copies the library owns in total.
     *
     * @return the total number of copies
     */
    public int getTotalCopies() {
        return totalCopies;
    }

    /**
     * Returns how many copies can still be borrowed.
     *
     * @return the number of copies on the shelf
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
     *
     * @throws IllegalStateException if all copies are already on the shelf
     */
    public void returnCopy() {
        if (availableCopies == totalCopies) {
            throw new IllegalStateException("All copies are already on the shelf");
        }
        availableCopies++;
    }

    @Override
    public String toString() {
        return getItemType() + " [" + itemId + "] " + title
                + " (" + availableCopies + "/" + totalCopies + " available)";
    }
}
