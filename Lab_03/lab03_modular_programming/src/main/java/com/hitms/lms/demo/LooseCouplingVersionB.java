package com.hitms.lms.demo;

import java.util.ArrayList;
import java.util.List;

/**
 * Task 3, Version B: loosely coupled. Everything {@code addItem} needs comes in as a
 * parameter and the result is returned, so there is no hidden static state.
 */
public final class LooseCouplingVersionB {

    private LooseCouplingVersionB() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Returns a new catalogue that contains the old items plus the new title.
     *
     * @param catalogue the current catalogue (it is not modified)
     * @param title the title to add
     * @return a new list with the title added at the end
     */
    public static List<String> addItem(List<String> catalogue, String title) {
        List<String> updated = new ArrayList<>(catalogue);
        updated.add(title);
        return updated;
    }
}
