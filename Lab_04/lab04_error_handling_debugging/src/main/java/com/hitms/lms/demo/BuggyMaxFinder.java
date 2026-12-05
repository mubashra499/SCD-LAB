package com.hitms.lms.demo;

/**
 * Task 3 (starting point): contains ONE deliberate bug for the debugging exercise.
 * Set a breakpoint on the loop and step through {@code findMax(new int[] {-5, -2, -9})}.
 */
public final class BuggyMaxFinder {

    private BuggyMaxFinder() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Returns the largest number in the array (buggy: wrong for all-negative arrays).
     *
     * @param numbers the numbers to search
     * @return the largest value, but 0 when every number is negative
     */
    public static int findMax(int[] numbers) {
        int maxValue = 0; // BUG: 0 is bigger than every number in {-5, -2, -9}
        for (int number : numbers) {
            if (number > maxValue) {
                maxValue = number;
            }
        }
        return maxValue;
    }
}
