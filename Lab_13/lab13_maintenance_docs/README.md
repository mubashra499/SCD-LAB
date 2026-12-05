# Lab 13 - Software Documentation II: Code Comments & Maintenance Docs

Maven project `lab13_maintenance_docs`: Lab 12 code after a comment/Javadoc audit, with `MAINTENANCE.md`.

| Task | Where |
|---|---|
| Task 1 - audit of comments and Javadoc, corrections | `docs/Task1_Comment_Audit_Report.md` (fixes are in `src/`) |
| Task 2 - `MAINTENANCE.md` and regenerated Javadoc | `MAINTENANCE.md`, `docs/Task2_Maintenance_Guide_and_Docs.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn clean install
mvn javadoc:javadoc
java -jar target/lab13_maintenance_docs-1.0.0.jar
```
