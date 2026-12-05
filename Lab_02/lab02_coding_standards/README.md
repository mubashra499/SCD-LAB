# Lab 02 - Coding Standards: Naming Conventions & Commenting

Maven project `lab02_coding_standards` (JDK 17+, Maven 3.8+).

| Task | Where |
|---|---|
| Task 1 - naming refactor | `util/LateFeeCalculator.java` (before: `docs/before_code/lib_fine.java.txt`) |
| Task 2 - Javadoc + inline comment | `util/PriceUtils.java` (before: `docs/before_code/PriceUtils_before.java.txt`) |
| Task 3 - Checkstyle | `checkstyle.xml`, `docs/Task_Walkthrough.md` |
| LO: apply standards to `Book` and `Member` | `model/Book.java`, `model/Member.java` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn clean package
java -cp target/classes com.hitms.lms.Lab02Demo
mvn checkstyle:check
```

## Notes

* The manual's "given" starter code (poorly named class, undocumented class) did not appear in the PDF, so the
  "before" versions in `docs/before_code/` are written by me to illustrate the same problems.
* Add your own screenshots of the Checkstyle runs (before and after) as evidence.
