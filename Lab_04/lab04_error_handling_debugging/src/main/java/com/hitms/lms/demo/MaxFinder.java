package com.hitms.lms.demo;

/**
 * Task 3 (fixed): the corrected version of {@link BuggyMaxFinder}.
 */
public final class MaxFinder {

    private MaxFinder() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Returns the largest number in the array.
     *
     * @param numbers the numbers to search, at least one value
     * @return the largest value
     * @throws IllegalArgumentException if the array is null or empty
     */
    public static int findMax(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required");
        }
        // Start from the first element, not from 0, so negative numbers work.
        int maxValue = numbers[0];
        for (int number : numbers) {
            if (number > maxValue) {
                maxValue = number;
            }
        }
        return maxValue;
    }
}
