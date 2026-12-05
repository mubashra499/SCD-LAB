# Lab 07 - Advanced OOP: Inheritance, Polymorphism & Abstraction

Maven project `lab07_oop`. The LMS from Lab 06 is extended: `Book` is now a subclass of the new abstract class
`LibraryItem`, and `DVD` and `Magazine` are added. `LibraryService` now works with any `LibraryItem`.

| Task | Where |
|---|---|
| Task 1 - hierarchy (`LibraryItem`, `Book`, `DVD`, `Magazine`, `super(...)`) | `src/main/java/com/hitms/lms/model/` |
| Task 2 - polymorphism and abstract-instantiation check | `Lab07Main.java`, `docs/AbstractInstantiationDemo.java.txt`, `docs/Task_Walkthrough.md` |
| LSP | `docs/Task_Walkthrough.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run

```
mvn clean package
java -cp target/classes com.hitms.lms.Lab07Main
```
Output of a real run: `expected_output/Lab07Main_output.txt`.
Real compiler message for the abstract class: `expected_output/abstract_instantiation_compile_error.txt`.
