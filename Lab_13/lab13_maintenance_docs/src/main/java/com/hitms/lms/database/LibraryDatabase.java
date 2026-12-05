package com.hitms.lms.database;

import com.hitms.lms.model.LibraryItem;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Singleton: the one shared "database" of library items (Task 1).
 *
 * <p>The constructor is private, so nobody can write {@code new LibraryDatabase()}. The only way to
 * obtain the object is {@link #getInstance()}, which creates it lazily on first use and then
 * always returns the same reference.
 */
public final class LibraryDatabase {

    private static LibraryDatabase instance;
    private static int instancesCreated = 0;

    private final Map<String, LibraryItem> items = new LinkedHashMap<>();

    private LibraryDatabase() {
        instancesCreated++;
    }

    /**
     * Returns the single shared instance, creating it the first time it is needed.
     * The method is {@code synchronized} so two threads cannot create two instances.
     *
     * @return the one and only database
     */
    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }
        return instance;
    }

    /**
     * Tells how many instances have ever been created. It is 0 before the first call of
     * {@link #getInstance()} and never more than 1 afterwards.
     *
     * @return the number of instances created so far
     */
    public static synchronized int getInstancesCreated() {
        return instancesCreated;
    }

    /**
     * Stores an item, replacing any item with the same id.
     *
     * @param item the item to store
     * @throws IllegalArgumentException if the item is null
     */
    public void save(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item must not be null");
        }
        items.put(item.getItemId(), item);
    }

    /**
     * Finds an item by its id.
     *
     * @param itemId the id to look for
     * @return the item, or an empty result if the id is unknown
     */
    public Optional<LibraryItem> find(String itemId) {
        return Optional.ofNullable(items.get(itemId));
    }

    /**
     * Returns how many items are stored.
     *
     * @return the number of stored items
     */
    public int count() {
        return items.size();
    }

    /**
     * Removes every stored item (useful between tests).
     */
    public void clear() {
        items.clear();
    }
}
