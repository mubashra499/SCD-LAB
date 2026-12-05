# Lab 14 - Open-Ended Lab / Project Defense: LibraryManagementSystem (final project)

Complete integrated Maven project (`LibraryManagementSystem`), combining everything from Labs 1-13:
hierarchy (Lab 7), design patterns (8), 43 JUnit 5 tests (9), CI workflow (10), refactored fines (11), Javadoc and
manuals (12, 13).

| Requirement | Where |
|---|---|
| End-to-end demo: add / issue / return / overdue notification | `src/main/java/com/hitms/lms/Main.java`, `expected_output/Main_output.txt` |
| Fresh-clone integration check | `scripts/fresh_clone_check.sh`, `docs/Task_Walkthrough.md` |
| Viva preparation | `docs/VIVA_PREPARATION.md` |
| Git history / PR log (your evidence) | not included - comes from your repository |
| Docs | `USER_MANUAL.md`, `MAINTENANCE.md`, `mvn javadoc:javadoc` |
| Post-lab Q1-Q3 (personal; drafts to edit) | `docs/POST_LAB_ANSWERS.md` |

## Build and run

```
mvn clean test package
java -jar target/LibraryManagementSystem-1.0.0.jar
mvn checkstyle:check
```
