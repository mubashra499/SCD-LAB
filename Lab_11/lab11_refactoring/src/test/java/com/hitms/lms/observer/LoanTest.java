package com.hitms.lms.observer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.hitms.lms.model.DVD;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Tests for the Observer pattern.
 */
class LoanTest {

    private final Loan loan = new Loan(new DVD("Inception", "D001"), "M001", LocalDate.of(2026, 11, 1));

    @Test
    void dueDateIsIssueDatePlusLoanPeriod() {
        assertEquals(LocalDate.of(2026, 11, 8), loan.getDueDate());
    }

    @Test
    void nobodyIsNotifiedBeforeOrOnTheDueDate() {
        List<Long> received = new ArrayList<>();
        loan.addObserver((l, days) -> received.add(days));
        assertEquals(0, loan.notifyOverdue(LocalDate.of(2026, 11, 8)));
        assertEquals(0, received.size());
    }

    @Test
    void everyObserverIsToldTheDaysOverdue() {
        List<Long> received = new ArrayList<>();
        loan.addObserver((l, days) -> received.add(days));
        loan.addObserver((l, days) -> received.add(days * 10));
        assertEquals(2, loan.notifyOverdue(LocalDate.of(2026, 11, 10)));
        assertEquals(List.of(2L, 20L), received);
    }
}
