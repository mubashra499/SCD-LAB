# Viva Preparation - likely questions with short answers

| Topic (lab) | Question | Short answer |
|---|---|---|
| Standards (2) | Why Checkstyle? | Enforces naming, whitespace and Javadoc rules automatically so the whole team writes consistent code. |
| Modularity (3) | How is the code modular? | Packages `model`, `service`, `util`, ... each with one responsibility; `LibraryUtils` is pure (no static state) so it is easy to reuse and test. |
| Errors (4) | Why is `BookUnavailableException` checked? | Out-of-stock is a normal business case that callers must handle; programmer errors use unchecked exceptions. |
| Debugging (4) | What was the `findMax` bug? | `maxValue` started at 0, so all-negative arrays returned 0; fix: start from `numbers[0]`. |
| Git (5, 6) | Why feature branches / PRs? | Keep `main` stable, enable review, allow parallel work. |
| OOP (7) | Where is polymorphism used? | `getLoanPeriodDays()` is overridden in `Book`, `DVD`, `Magazine`; `LibraryService` and `Loan` only use `LibraryItem`. |
| Patterns (8) | Why Singleton for the database? | One shared store; created lazily, `getInstance()` is synchronised to stay safe with threads. Risk: global state (tests must call `clear()`). |
| Patterns (8) | Why Factory? | Callers do not depend on concrete classes; new item types change only the factory. |
| Patterns (8) | Why Observer? | `Loan` can notify any number of listeners (lambdas) without knowing them. |
| Testing (9) | What do you test? | 43 JUnit 5 tests: normal behaviour, edge cases (zero copies, missing title, duplicates), exceptions with `assertThrows`, patterns. |
| CI (10) | What does the pipeline do? | On every push to `main`: checkout, JDK 17, `mvn -B test`. |
| Refactoring (11) | What changed in the fine code? | Magic numbers 5 / 0.5 / 20 became constants; extracted `computeRawFine` and `applyCap`; a test compares old and new for hundreds of inputs. |
| Docs (12, 13) | Javadoc vs user manual vs maintenance guide? | API docs for developers (generated); user manual for librarians; maintenance guide for contributors (build, design decisions, extension). |

Tip: be ready to open any class and explain it line by line, and to change a small thing live (for example a loan period).
