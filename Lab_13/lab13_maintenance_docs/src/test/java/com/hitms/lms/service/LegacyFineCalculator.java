package com.hitms.lms.service;

/**
 * The ORIGINAL, un-refactored method (Lab 11 Task 1). Kept in the test folder only,
 * so the tests can prove that the refactored code behaves identically.
 */
final class LegacyFineCalculator {

    private LegacyFineCalculator() {
        // Not meant to be instantiated.
    }

    static double calculateFine(int daysOverdue) {
        if (daysOverdue <= 5) {
            return 0;
        }
        double fine = (daysOverdue - 5) * 0.5;
        if (fine > 20) {
            fine = 20;
        }
        return fine;
    }
}
