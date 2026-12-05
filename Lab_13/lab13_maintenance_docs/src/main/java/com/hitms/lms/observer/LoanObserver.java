package com.hitms.lms.observer;

/**
 * Observer (Task 3): anyone who wants to be told that a loan is overdue.
 * Because it has exactly one abstract method, a lambda expression can be used as an observer.
 */
@FunctionalInterface
public interface LoanObserver {

    /**
     * Called by the loan when its due date has passed.
     *
     * @param loan the overdue loan
     * @param daysOverdue how many days past the due date it is
     */
    void onOverdue(Loan loan, long daysOverdue);
}
