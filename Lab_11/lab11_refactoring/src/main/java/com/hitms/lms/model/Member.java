package com.hitms.lms.model;

/**
 * A registered member of the library.
 */
public class Member {

    private final String memberId;
    private final String name;

    /**
     * Creates a member.
     *
     * @param memberId the unique member identifier, for example "M001"
     * @param name the member's full name
     */
    public Member(String memberId, String name) {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("Member id must not be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.memberId = memberId;
        this.name = name;
    }

    /**
     * Returns the member identifier.
     *
     * @return the unique member id
     */
    public String getMemberId() {
        return memberId;
    }

    /**
     * Returns the member's name.
     *
     * @return the full name
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return memberId + " - " + name;
    }
}
