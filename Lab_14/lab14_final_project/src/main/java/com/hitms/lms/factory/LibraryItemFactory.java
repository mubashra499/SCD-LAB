package com.hitms.lms.factory;

import com.hitms.lms.model.Book;
import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Magazine;
import java.util.Locale;

/**
 * Factory (Task 2): hides the decision of which concrete class to create.
 * Calling code only knows the common type {@link LibraryItem}.
 */
public final class LibraryItemFactory {

    private LibraryItemFactory() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Creates the right kind of library item for the given type name.
     *
     * @param itemType "book", "dvd" or "magazine" (upper or lower case, surrounding spaces ignored)
     * @param title the item title
     * @param itemId the unique item id
     * @return a new {@link Book}, {@link DVD} or {@link Magazine}
     * @throws IllegalArgumentException if the type is null or not supported
     */
    public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
        if (itemType == null) {
            throw new IllegalArgumentException("Item type must not be null");
        }
        switch (itemType.trim().toLowerCase(Locale.ROOT)) {
            case "book":
                return new Book(title, itemId);
            case "dvd":
                return new DVD(title, itemId);
            case "magazine":
                return new Magazine(title, itemId);
            default:
                throw new IllegalArgumentException("Unknown item type: " + itemType);
        }
    }
}
