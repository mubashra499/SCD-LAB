# Lab 08 - Design Patterns: Task Walkthrough

| Pattern | Class(es) | Idea |
|---|---|---|
| Singleton | `database/LibraryDatabase` | private constructor + `static synchronized getInstance()` that creates the object lazily |
| Factory | `factory/LibraryItemFactory` | one static method `createLibraryItem(itemType, title, itemId)` decides which subclass to build |
| Observer | `observer/LoanObserver`, `observer/Loan` | `Loan` keeps a list of observers and calls them from `notifyOverdue(today)` |

## Task 1 - Singleton

`LibraryDatabase.getInstance()` called twice returns the same reference (`first == second` is `true`), and an
internal counter shows `getInstancesCreated() == 1`. The class is `final` and the constructor is private, so a second
instance cannot be created from outside.

## Task 2 - Factory

`createLibraryItem("book" | "dvd" | "magazine", ...)` returns a `Book`, `DVD` or `Magazine` typed as `LibraryItem`;
upper/lower case is ignored. An unknown type (`"vinyl"`) throws `IllegalArgumentException`.

## Task 3 - Observer and wiring all three

`LoanObserver` is a `@FunctionalInterface`, so the two observers in `Lab08Main` are lambdas (an e-mail alert and a
librarian dashboard line). `Loan.notifyOverdue(LocalDate today)` does nothing before the due date and alerts every
observer afterwards. The driver:

1. gets the Singleton database,
2. creates items with the Factory and saves them in the database,
3. loads the DVD back from the database, creates a `Loan` (due date = issue date + DVD loan period of 7 days),
4. registers two observers and runs `notifyOverdue` on two dates (not overdue / overdue).

Real output: `expected_output/Lab08Main_output.txt`. Dates in the driver are fixed so that the output never changes.

## Trade-offs and appropriate use

| Pattern | Use it when | Trade-off / risk |
|---|---|---|
| Singleton | exactly one shared resource is needed (configuration, connection pool, the library database) | global state that is hard to test and hides dependencies; unsynchronised lazy creation can create two instances in multi-threaded code (here fixed with `synchronized`) |
| Factory | callers should not know or care which concrete class is created, or creation logic may change | one more class to maintain; a `switch` must be updated when a new type is added (open/closed principle) |
| Observer | one event must reach several independent listeners without the subject knowing them | notification order is not guaranteed, listeners that throw exceptions can disturb the others, and forgotten observers can leak memory |
