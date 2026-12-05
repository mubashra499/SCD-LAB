package com.hitms.lms.exception;

/**
 * Checked exception thrown when a book cannot be issued because it is not in the catalogue
 * or has no copies left.
 *
 * <p>It extends {@link Exception} (not {@link RuntimeException}) so the compiler forces callers
 * to handle it or declare it with {@code throws}.
 */
public class BookUnavailableException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a descriptive message.
     *
     * @param message explains why the book is unavailable
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
