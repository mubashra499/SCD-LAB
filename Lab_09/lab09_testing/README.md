# Lab 09 - Software Testing Techniques & Automated Testing Frameworks

Maven project `lab09_testing`: the LMS from Lab 08 plus a JUnit 5 test suite (38 tests).

| Task | Where |
|---|---|
| Task 1 - unit tests for `addBook`, `issueBook`, `returnBook` | `src/test/java/com/hitms/lms/service/LibraryServiceTest.java` |
| Task 2 - edge cases, `assertThrows`, running `mvn test` | same file, `docs/Task_Walkthrough.md` |
| Tests for the other classes | `src/test/java/com/hitms/lms/{model,factory,database,observer,util}` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn test                    # runs the suite (needs internet the first time to download JUnit)
mvn clean test package      # full build
```

**Note:** the test run could not be captured here (see `expected_output/test_run_summary.md`).
Attach your own `mvn test` screenshot.
