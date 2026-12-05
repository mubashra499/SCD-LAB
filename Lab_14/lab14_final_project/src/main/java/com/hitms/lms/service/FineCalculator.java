package com.hitms.lms.service;

/**
 * Calculates the fine for an overdue library item (Lab 11, after refactoring).
 *
 * <p>Rules: no fine during the grace period, then a fixed rate for every extra day,
 * and the total can never exceed a maximum.
 */
public final class FineCalculator {

    /** Number of overdue days that are free of charge. */
    public static final int GRACE_PERIOD_DAYS = 5;

    /** Fine charged for each overdue day after the grace period. */
    public static final double DAILY_RATE = 0.5;

    /** The largest fine a single item can ever cost. */
    public static final double MAX_FINE = 20.0;

    private FineCalculator() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Calculates the fine for an item that is overdue.
     *
     * @param daysOverdue how many days past the due date the item is
     * @return the fine, between 0 and {@link #MAX_FINE}
     */
    public static double calculateFine(int daysOverdue) {
        if (daysOverdue <= GRACE_PERIOD_DAYS) {
            return 0.0;
        }
        return applyCap(computeRawFine(daysOverdue));
    }

    private static double computeRawFine(int daysOverdue) {
        return (daysOverdue - GRACE_PERIOD_DAYS) * DAILY_RATE;
    }

    private static double applyCap(double fine) {
        return Math.min(fine, MAX_FINE);
    }
}
