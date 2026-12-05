package com.hitms.lms;

import com.hitms.lms.service.FineCalculator;

/**
 * Shows the refactored fine calculation for a few overdue periods.
 */
public final class Lab11Main {

    private Lab11Main() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        int[] days = {0, 5, 6, 10, 45, 100};
        for (int daysOverdue : days) {
            System.out.println(daysOverdue + " days overdue -> fine "
                    + FineCalculator.calculateFine(daysOverdue));
        }
    }
}
