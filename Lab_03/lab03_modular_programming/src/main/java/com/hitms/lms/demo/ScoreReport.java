package com.hitms.lms.demo;

/**
 * Task 1: method decomposition. The original single block (see docs/Task1_Before.md)
 * is split into one method that calculates and one that prints.
 */
public final class ScoreReport {

    private ScoreReport() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Calculates the average of an array of scores.
     *
     * @param scores the scores, at least one value
     * @return the average score
     * @throws IllegalArgumentException if the array is null or empty
     */
    public static double calculateAverage(int[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("At least one score is required");
        }
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        return (double) total / scores.length;
    }

    /**
     * Prints a short report containing the average of the scores.
     *
     * @param scores the scores to report on
     */
    public static void printReport(int[] scores) {
        double average = calculateAverage(scores);
        System.out.println("Number of scores: " + scores.length);
        System.out.println("Average score: " + average);
    }
}
