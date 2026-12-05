# Lab 03 - Modular Programming

Maven project `lab03_modular_programming` (JDK 17+, Maven 3.8+).

Package structure (`com.hitms.lms`):

```
model/    Book, Member                         (data)
service/  LibraryService                       (business logic)
util/     LibraryUtils                         (reusable helpers - Task 2)
demo/     ScoreReport (Task 1), TightCouplingVersionA / LooseCouplingVersionB (Task 3)
Main.java runs everything (imports across packages)
```

| Task | Where |
|---|---|
| Task 1 - method decomposition | `demo/ScoreReport.java`, starting code in `docs/Task1_Before.md` |
| Task 2 - `LibraryUtils` + `Main` | `util/LibraryUtils.java`, `Main.java` |
| Task 3 - coupling comparison | `demo/*Version*.java`, answers in `docs/Task3_Coupling_Answers.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn clean package
java -cp target/classes com.hitms.lms.Main
```
(or `mvn compile exec:java`). Output is in `expected_output/Main_output.txt`; it was produced by running this code.

Check style: `mvn checkstyle:check`
