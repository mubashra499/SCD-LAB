# Lab 13 - Task 1: Comment & Javadoc Audit Report

Scope: `LibraryService.java`, `LibraryItem.java`, `Book.java`, `DVD.java`, `Magazine.java`, plus the other classes
and `USER_MANUAL.md`. Method: every comment and Javadoc sentence was compared with what the code actually does
(and with the tests).

## Findings and corrections

| # | Location | What the text said | What the code does | Correction |
|---|---|---|---|---|
| 1 | `LibraryDatabase.getInstancesCreated()` | "...which should always be 1" | returns **0** until `getInstance()` is called for the first time | Now says it is 0 before the first call and never more than 1 afterwards |
| 2 | `LibraryItemFactory.createLibraryItem` (`@param itemType`) | "upper or lower case" | the type name is also **trimmed** (`"  DvD "` works; covered by a test) | Added "surrounding spaces ignored" |
| 3 | `USER_MANUAL.md`, "Register a member" | "The member receives an id" | the caller **supplies** the id (`new Member("M001", ...)`); nothing generates it | Now says the member is stored under the id you give |

## Checked and found correct

* `LibraryItem` / `Book` / `DVD` / `Magazine`: loan periods 21 / 7 / 3 days match the constants.
* `LibraryService`: `@throws` clauses match the exceptions really thrown (including the `IllegalStateException` from `returnBook`).
* `FineCalculator`: grace period 5, rate 0.5 and cap 20 in Javadoc, `USER_MANUAL.md` and tests agree.
* The inline comment in `issueBook` ("Returns: int, the number of copies still available...") matches the return statement.

## Why it matters

A wrong comment is trusted by the next developer. For example, a test that asserted `getInstancesCreated() == 1` *before*
the first `getInstance()` call would have failed even though the Javadoc promised it. The corrected text is in the source.

> Note for your own submission: re-do this audit on **your** copy of the code. If you changed anything in earlier labs,
> your findings may differ; the three items above are the real discrepancies found in this code base.
