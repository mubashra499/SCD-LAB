# Lab 08 - Design Patterns: Singleton, Factory, Observer

Maven project `lab08_design_patterns`. It extends Lab 07 with three new packages.

| Task | Where |
|---|---|
| Task 1 - Singleton `LibraryDatabase` | `src/main/java/com/hitms/lms/database/LibraryDatabase.java` |
| Task 2 - Factory `createLibraryItem` | `.../factory/LibraryItemFactory.java` |
| Task 3 - Observer `LoanObserver`, `Loan`, driver | `.../observer/`, `Lab08Main.java` |
| Trade-offs of each pattern | `docs/Task_Walkthrough.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn clean package
java -cp target/classes com.hitms.lms.Lab08Main
```
Output of a real run: `expected_output/Lab08Main_output.txt`.
