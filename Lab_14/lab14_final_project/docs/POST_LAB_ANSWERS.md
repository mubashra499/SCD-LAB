# Lab 14 - Post-Lab Conceptual Review & Critical Analysis

> **These three questions ask about *your own* experience.** The answers below are drafts based on this code base;
> read them, change anything that was not true for you, and add your own details before you submit.

**Q1. Which design pattern from the semester proved most useful in your final implementation, and why?**

The **Observer** pattern. In the final program a `Loan` knows nothing about e-mail, dashboards or fines; it only calls
every registered `LoanObserver`. In `Main` one lambda prints the overdue notice and calculates the fine, and a second
reaction could be added without changing `Loan` at all, which keeps the code loosely coupled and easy to test (the tests
register their own lambdas). The **Factory** was a close second because adding an item type touches only one class.

**Q2. What was the most significant defect you encountered across the project, and how did testing or debugging help resolve it?**

The clearest defect in the course material was the `findMax` bug of Lab 04: `maxValue` started at 0, so an array of
only negative numbers returned 0. Stepping through with the debugger showed `maxValue` never changing, which
made the cause obvious in a few steps; a unit test with `{-5, -2, -9}` would now catch it automatically. Another real
catch came from the Lab 13 audit: a Javadoc sentence claimed an instance counter was "always 1" although it is 0 before
first use. *(Replace this with a defect you actually met in your own work if it differs.)*

**Q3. If you were to continue developing the Library Management System, what would you refactor or add next?**

(1) Persistence: store items, members and loans in a file or database instead of memory, hiding it behind an interface so
`LibraryService` does not change. (2) A real `Loan` record in the service (who has which item, return dates) so that
fines are calculated automatically on return. (3) A console or GUI menu so librarians can use the system without code.
(4) Replace the title as catalogue key by the item id, so two different items may share a title, and add searching by
author. (5) Use `Clock` injection instead of passing dates everywhere.
