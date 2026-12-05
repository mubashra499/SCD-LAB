# Lab 07 - Task Walkthrough

## Task 1 - Designing the class hierarchy

```
LibraryItem (abstract)  - title, itemId, copies, abstract getLoanPeriodDays()
   |-- Book      (21 days, plus an author)
   |-- DVD       (7 days)
   `-- Magazine  (3 days)
```

* `LibraryItem` is `abstract` and declares `public abstract int getLoanPeriodDays();`.
* `Book`, `DVD` and `Magazine` use `extends LibraryItem` and **override** `getLoanPeriodDays()` with their own value.
* Constructors call `super(title, itemId)` (or `super(title, itemId, copies)`) so the validation and field set-up
  written once in `LibraryItem` is reused instead of copied.

## Task 2 - Demonstrating polymorphism

`Lab07Main` puts one `Book`, one `DVD` and one `Magazine` in a `List<LibraryItem>`, loops over it and calls
`getLoanPeriodDays()`. The output (`expected_output/Lab07Main_output.txt`) shows 21, 7 and 3 days: Java picks the
subtype's method at runtime (dynamic dispatch).

**Abstract instantiation check.** Copy `docs/AbstractInstantiationDemo.java.txt` to
`src/main/java/com/hitms/lms/AbstractInstantiationDemo.java` and compile. The compiler stops with:

```
error: LibraryItem is abstract; cannot be instantiated
```

(real compiler output saved in `expected_output/abstract_instantiation_compile_error.txt`). Delete the file again
afterwards so the project builds. Java reports this at compile time, whereas a Python abstract class would only raise a
`TypeError` when the program runs.

## Liskov Substitution Principle (learning outcome)

Anywhere the code expects a `LibraryItem` it must work with a `Book`, `DVD` or `Magazine` without surprises.
The subclasses keep the superclass contract:

* `getLoanPeriodDays()` always returns a positive number, as the `LibraryItem` Javadoc promises;
* no subclass adds a stricter precondition to `issueCopy()` / `returnCopy()` or throws unexpected exception types;
* `LibraryService` only talks to `LibraryItem` and never checks `instanceof`, and it works unchanged with all three types.

A subclass such as `ReferenceBook` that throws an exception whenever it is issued would **break** LSP, because code
written for `LibraryItem` would suddenly fail; it should not extend `LibraryItem` (or the hierarchy should separate
"lendable" items from non-lendable ones).
