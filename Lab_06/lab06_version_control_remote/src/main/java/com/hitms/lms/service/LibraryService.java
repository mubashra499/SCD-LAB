package com.hitms.lms.service;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.Member;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Business logic of the library: keeps the catalogue of books and the list of members.
 *
 * <p>The service depends only on the model classes, so it can be reused and tested on its own.
 */
public class LibraryService {

    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    /**
     * Adds a book to the catalogue.
     *
     * @param book the book to add
     * @throws IllegalArgumentException if the book is null or its title is already in the catalogue
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book must not be null");
        }
        String key = keyFor(book.getTitle());
        if (books.containsKey(key)) {
            throw new IllegalArgumentException("Book already in catalogue: " + book.getTitle());
        }
        books.put(key, book);
    }

    /**
     * Looks a book up by its title, ignoring upper and lower case.
     *
     * @param title the title to search for
     * @return the matching book, or an empty result if the title is not in the catalogue
     */
    public Optional<Book> findBookByTitle(String title) {
        return Optional.ofNullable(books.get(keyFor(title)));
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
     * Issues one copy of a book.
     *
     * @param title the title to issue
     * @return the number of copies still available after the issue
     * @throws BookUnavailableException if the title is not in the catalogue or has no copies left
     */
    public int issueBook(String title) throws BookUnavailableException {
        Book book = books.get(keyFor(title));
        if (book == null) {
            throw new BookUnavailableException("'" + title + "' is not in the catalogue");
        }
        if (book.getAvailableCopies() == 0) {
            throw new BookUnavailableException(
                    "No copies of '" + book.getTitle() + "' are available");
        }
        book.issueCopy();
        // Returns: int, the number of copies still available after this issue.
        return book.getAvailableCopies();
    }

    /**
     * Takes one returned copy back onto the shelf.
     *
     * @param title the title that is being returned
     * @return the number of copies available after the return
     * @throws IllegalArgumentException if the title is not in the catalogue
     */
    public int returnBook(String title) {
        Book book = books.get(keyFor(title));
        if (book == null) {
            throw new IllegalArgumentException("'" + title + "' is not in the catalogue");
        }
        book.returnCopy();
        return book.getAvailableCopies();
    }

    /**
     * Returns how many titles are in the catalogue.
     *
     * @return the number of different titles
     */
    public int getBookCount() {
        return books.size();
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
     * Finds a registered member by id.
     *
     * @param memberId the member id to look for
     * @return the member, or an empty result if the id is not registered
     */
    public Optional<Member> findMemberById(String memberId) {
        return Optional.ofNullable(members.get(memberId));
    }

    private static String keyFor(String title) {
        return title == null ? "" : title.trim().toLowerCase(Locale.ROOT);
    }
}
