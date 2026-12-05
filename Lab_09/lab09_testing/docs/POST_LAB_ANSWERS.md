# Lab 09 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is the difference between unit testing and integration testing?**

A *unit test* checks one small piece (a method or class) in isolation, with its dependencies replaced or kept
trivial; it is fast and points straight to the faulty method (for example, `LibraryUtilsTest` for `daysBetween`).
An *integration test* checks that several real components work together correctly, such as `LibraryService`, the
database singleton and the observer together, or a service with a real database. Integration tests find mistakes in
the connections between classes (wrong assumptions, data formats) but are slower and harder to diagnose. A healthy
project has many unit tests and fewer integration tests.

**Q2. Why is `assertThrows` useful when testing exception-handling code such as `BookUnavailableException`?**

Throwing the right exception is part of the method's contract, so it must be tested. `assertThrows(BookUnavailableException.class, () -> service.issueBook(...))`
passes only if that exact type is thrown, fails if nothing is thrown or a different exception appears, and returns the
exception so the test can also check the message. It replaces clumsy `try/catch` + `fail()` code and makes the
expected behaviour easy to read.

**Q3. Explain what an edge case is and give one edge case you tested in this lab.**

An edge case is an input or situation at the boundary of what the code supports, where bugs often hide: zero, empty,
`null`, the first or last element, the maximum or minimum value, duplicates. One I tested: issuing a book that has zero
copies left (the 4th `issueBook` on a title with 3 copies), which must throw `BookUnavailableException` instead of
producing a negative copy count. Others: issuing a title that does not exist, and returning a book when all copies
are already on the shelf.
