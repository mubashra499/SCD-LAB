package com.hitms.lms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Behaviour-preservation tests for the refactored FineCalculator.
 */
class FineCalculatorTest {

    private static final double DELTA = 0.0001;

    @Test
    void noFineInsideTheGracePeriod() {
        assertEquals(0.0, FineCalculator.calculateFine(0), DELTA);
        assertEquals(0.0, FineCalculator.calculateFine(5), DELTA);
    }

    @Test
    void finePerDayStartsAfterTheGracePeriod() {
        assertEquals(0.5, FineCalculator.calculateFine(6), DELTA);
        assertEquals(2.5, FineCalculator.calculateFine(10), DELTA);
    }

    @Test
    void fineIsCappedAtTheMaximum() {
        assertEquals(20.0, FineCalculator.calculateFine(45), DELTA);
        assertEquals(20.0, FineCalculator.calculateFine(1000), DELTA);
    }

    @Test
    void negativeDaysGiveNoFine() {
        assertEquals(0.0, FineCalculator.calculateFine(-3), DELTA);
    }

    @Test
    void refactoredVersionMatchesTheOriginalForEveryInput() {
        for (int days = -10; days <= 500; days++) {
            assertEquals(LegacyFineCalculator.calculateFine(days),
                    FineCalculator.calculateFine(days), DELTA);
        }
    }
}
