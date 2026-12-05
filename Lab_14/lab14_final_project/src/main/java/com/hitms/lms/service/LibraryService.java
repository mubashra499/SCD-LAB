package com.hitms.lms.service;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.LibraryItem;
import com.hitms.lms.model.Member;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Business logic of the library: the catalogue of items and the list of members.
 *
 * <p>The catalogue holds any {@link LibraryItem} (books, DVDs, magazines) and treats them all
 * the same way, which is polymorphism at work.
 */
public class LibraryService {

    private final Map<String, LibraryItem> catalogue = new HashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    /**
     * Creates an empty library with no items and no members.
     */
    public LibraryService() {
        // Both collections start empty.
    }

    /**
     * Adds any kind of item to the catalogue.
     *
     * @param item the item to add
     * @throws IllegalArgumentException if the item is null or its title is already in the catalogue
     */
    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item must not be null");
        }
        String key = keyFor(item.getTitle());
        if (catalogue.containsKey(key)) {
            throw new IllegalArgumentException("Item already in catalogue: " + item.getTitle());
        }
        catalogue.put(key, item);
    }

    /**
     * Adds a book to the catalogue.
     *
     * @param book the book to add
     * @throws IllegalArgumentException if the book is null or its title is already in the catalogue
     */
    public void addBook(Book book) {
        addItem(book);
    }

    /**
     * Looks an item up by its title, ignoring upper and lower case.
     *
     * @param title the title to search for
     * @return the matching item, or an empty result if the title is not in the catalogue
     */
    public Optional<LibraryItem> findItemByTitle(String title) {
        return Optional.ofNullable(catalogue.get(keyFor(title)));
    }

    /**
     * Issues one copy of an item.
     *
     * @param title the title to issue
     * @return the number of copies still available after the issue
     * @throws BookUnavailableException if the title is not in the catalogue or has no copies left
     */
    public int issueBook(String title) throws BookUnavailableException {
        LibraryItem item = catalogue.get(keyFor(title));
        if (item == null) {
            throw new BookUnavailableException("'" + title + "' is not in the catalogue");
        }
        if (item.getAvailableCopies() == 0) {
            throw new BookUnavailableException(
                    "No copies of '" + item.getTitle() + "' are available");
        }
        item.issueCopy();
        // Returns: int, the number of copies still available after this issue.
        return item.getAvailableCopies();
    }

    /**
     * Takes one returned copy back onto the shelf.
     *
     * @param title the title that is being returned
     * @return the number of copies available after the return
     * @throws IllegalArgumentException if the title is not in the catalogue
     * @throws IllegalStateException if every copy is already on the shelf
     */
    public int returnBook(String title) {
        LibraryItem item = catalogue.get(keyFor(title));
        if (item == null) {
            throw new IllegalArgumentException("'" + title + "' is not in the catalogue");
        }
        item.returnCopy();
        return item.getAvailableCopies();
    }

    /**
     * Registers a new member.
     *
     * @param member the member to register
     * @throws IllegalArgumentException if the member is null or the id is already registered
     */
    public void registerMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member must not be null");
        }
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException(
                    "Member already registered: " + member.getMemberId());
        }
        members.put(member.getMemberId(), member);
    }

    /**
     * Finds a registered member by id.
     *
     * @param memberId the member id to look for
     * @return the member, or an empty result if the id is not registered
     */
    public Optional<Member> findMemberById(String memberId) {
        return Optional.ofNullable(members.get(memberId));
    }

    /**
     * Returns how many different titles are in the catalogue.
     *
     * @return the number of titles
     */
    public int getItemCount() {
        return catalogue.size();
    }

    /**
     * Returns how many members are registered.
     *
     * @return the number of members
     */
    public int getMemberCount() {
        return members.size();
    }

    /**
     * Returns a read-only copy of all catalogue items.
     *
     * @return an unmodifiable list of the items
     */
    public List<LibraryItem> getItems() {
        return Collections.unmodifiableList(new ArrayList<>(catalogue.values()));
    }

    private static String keyFor(String title) {
        return title == null ? "" : title.trim().toLowerCase(Locale.ROOT);
    }
}
