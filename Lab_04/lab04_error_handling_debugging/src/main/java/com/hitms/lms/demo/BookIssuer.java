package com.hitms.lms.demo;

import com.hitms.lms.exception.BookUnavailableException;

/**
 * Task 2: raising a custom checked exception.
 */
public final class BookIssuer {

    private BookIssuer() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Issues one copy and returns the new copy count.
     *
     * @param availableCopies copies on the shelf before the issue
     * @param title the title being issued
     * @return the number of copies left after the issue
     * @throws BookUnavailableException if no copy is available
     */
    public static int issueBook(int availableCopies, String title) throws BookUnavailableException {
        if (availableCopies == 0) {
            throw new BookUnavailableException("No copies of '" + title + "' are available");
        }
        return availableCopies - 1;
    }
}
