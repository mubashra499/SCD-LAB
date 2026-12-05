package com.hitms.lms.observer;

import com.hitms.lms.model.LibraryItem;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Observer pattern subject: a loan that keeps a list of observers
 * and tells them when it is overdue.
 */
public class Loan {

    private final LibraryItem item;
    private final String memberId;
    private final LocalDate dueDate;
    private final List<LoanObserver> observers = new ArrayList<>();

    /**
     * Creates a loan. The due date is the issue date plus the item's own loan period,
     * which is a nice use of polymorphism.
     *
     * @param item the borrowed item
     * @param memberId the id of the member who borrowed it
     * @param issueDate the day the item was issued
     */
    public Loan(LibraryItem item, String memberId, LocalDate issueDate) {
        this.item = item;
        this.memberId = memberId;
        this.dueDate = issueDate.plusDays(item.getLoanPeriodDays());
    }

    /**
     * Registers an observer that wants to be told about overdue loans.
     *
     * @param observer the observer, for example a lambda
     */
    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /**
     * Alerts every registered observer if the due date has passed.
     *
     * @param today the date to compare with the due date
     * @return how many observers were notified (0 if the loan is not overdue)
     */
    public int notifyOverdue(LocalDate today) {
        if (!today.isAfter(dueDate)) {
            return 0;
        }
        long daysOverdue = ChronoUnit.DAYS.between(dueDate, today);
        for (LoanObserver observer : observers) {
            observer.onOverdue(this, daysOverdue);
        }
        return observers.size();
    }

    /**
     * Returns the borrowed item.
     *
     * @return the item
     */
    public LibraryItem getItem() {
        return item;
    }

    /**
     * Returns the id of the borrowing member.
     *
     * @return the member id
     */
    public String getMemberId() {
        return memberId;
    }

    /**
     * Returns the due date.
     *
     * @return the day by which the item must be returned
     */
    public LocalDate getDueDate() {
        return dueDate;
    }
}
