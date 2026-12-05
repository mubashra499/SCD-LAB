# Lab 04 - Error Handling and Debugging

Maven project `lab04_error_handling_debugging` (JDK 17+, Maven 3.8+). It also contains the LMS classes from
Lab 03, now extended with `BookUnavailableException`, `issueBook` and `returnBook`.

| Task | Where |
|---|---|
| Task 1 - `safeDivide` | `demo/ExceptionBasics.java` |
| Task 2 - custom checked exception | `exception/BookUnavailableException.java`, `demo/BookIssuer.java`, `service/LibraryService.issueBook` |
| Task 3 - debugging | `demo/BuggyMaxFinder.java` (bug), `demo/MaxFinder.java` (fix), `docs/Task3_Debugging_Walkthrough.md` |
| Task 4 - logging to `app.log` | `demo/ProgressTask.java`, `docs/Task4_Logging.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn clean package
java -cp target/classes com.hitms.lms.Lab04Main
```
(or `mvn compile exec:java`). The program creates `app.log` in the folder where you start it.
Output of a real run: `expected_output/Lab04Main_output.txt` and `expected_output/app.log.sample.txt`.

## Evidence you must add yourself

A screenshot of your IDE debugger paused inside `BuggyMaxFinder.findMax` (Task 3).
