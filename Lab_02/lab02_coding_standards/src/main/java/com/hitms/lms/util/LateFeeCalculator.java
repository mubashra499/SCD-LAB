package com.hitms.lms.util;

/**
 * Task 1 (after): the badly named class from {@code docs/before_code/lib_fine.java.txt},
 * renamed so that the names explain what the code does.
 */
public final class LateFeeCalculator {

    private LateFeeCalculator() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Calculates the late fee for an overdue item.
     *
     * @param daysLate how many days the item is overdue
     * @param ratePerDay the fee charged for each late day
     * @return the total late fee
     */
    public static double calculateLateFee(int daysLate, double ratePerDay) {
        double totalFee = daysLate * ratePerDay;
        return totalFee;
    }
}
