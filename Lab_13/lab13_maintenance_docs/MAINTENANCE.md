# Maintenance Guide - Library Management System

For developers who join the project. Requirements: JDK 17+, Maven 3.8+, Git.

## Build, test, run

| Goal | Command |
|---|---|
| Build everything | `mvn clean install` |
| Run the tests (JUnit 5) | `mvn test` |
| Check coding style | `mvn checkstyle:check` |
| Generate API docs | `mvn javadoc:javadoc` (open `target/site/apidocs/index.html`) |
| Run the demo from the JAR | `java -jar target/lab13_maintenance_docs-1.0.0.jar` |
| Run the demo from classes | `java -cp target/classes com.hitms.lms.Lab11Main` |
| Run another demo | `mvn compile exec:java -Dexec.mainClass=com.hitms.lms.Lab08Main` |

## Project layout (`com.hitms.lms`)

```
model/      LibraryItem (abstract) -> Book, DVD, Magazine; Member
service/    LibraryService (catalogue + members), FineCalculator
util/       LibraryUtils (formatTitle, daysBetween)
exception/  BookUnavailableException (checked)
database/   LibraryDatabase (Singleton)
factory/    LibraryItemFactory (Factory)
observer/   Loan, LoanObserver (Observer)
```
Tests mirror these packages in `src/test/java`.

## Non-obvious design decisions

* **Checked vs unchecked exceptions:** running out of copies (`BookUnavailableException`) is a normal business case, so it
  is *checked*. Misuse (null, duplicates, returning a book that is not out) throws unchecked exceptions.
* **Titles are the catalogue key** in `LibraryService`, compared ignoring case and surrounding spaces. Two items with the same title are rejected.
* **`LibraryDatabase` is a Singleton**, shared by the whole program. Call `clear()` in tests, otherwise tests influence each other.
* **Dates are passed in** (`Loan.notifyOverdue(today)`) instead of reading the clock, so behaviour can be tested.
* **Fine rules** are the constants in `FineCalculator`; change the rule there only.

## How to extend

* *New item type* (for example `AudioBook`): extend `LibraryItem`, implement `getLoanPeriodDays()`, add a `case` to
  `LibraryItemFactory`, add tests and update `USER_MANUAL.md`.
* *New overdue reaction:* register another `LoanObserver` lambda on the `Loan`; no existing code changes.

## Rules for contributors

* Follow the style in `checkstyle.xml`; `mvn checkstyle:check` must pass.
* Every public class and method needs Javadoc (`@param`, `@return`, `@throws`).
* `mvn test` must pass before you open a pull request; CI (see Lab 10) runs the same command.
* Use branches and pull requests, with commit messages like `feat: ...`, `fix: ...`, `docs: ...`.
