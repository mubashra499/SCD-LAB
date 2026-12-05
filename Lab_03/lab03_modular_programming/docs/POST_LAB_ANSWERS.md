# Lab 03 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is the difference between high cohesion and low coupling, and why are both desirable?**

*Cohesion* describes how closely the parts **inside** one module belong together. High cohesion means a class or
method has one well-defined purpose (for example `LibraryUtils` only holds library helpers). *Coupling* describes how much
**different** modules depend on each other. Low coupling means a module can be changed or replaced without forcing
changes elsewhere. Both are desirable because high cohesion makes each piece easy to understand and name, while low
coupling lets pieces be developed, tested and reused independently, so changes stay local and bugs are easier to isolate.

**Q2. Why is it good practice to put reusable helper methods in a separate util package rather than the main class?**

A separate `util` package keeps `Main` focused on starting the program, while helpers such as `formatTitle` and
`daysBetween` can be imported and reused by any class (service, tests, other programs) without copying code. It
also keeps related helpers in one findable place, lets different people work on different packages, and lets the
helpers be tested without running the whole application.

**Q3. What would happen to testability if `LibraryUtils.daysBetween` relied on a static, mutable "current date" field instead of taking dates as parameters?**

Tests would depend on hidden global state: the result would change with the field's value (or the real clock),
tests would have to set and reset the field before and after each run, and tests running in any order or in
parallel could affect each other. Results would be harder to repeat and bugs harder to reproduce. Taking both dates as
parameters makes the method a pure function: the same inputs always give the same output, so a test can state
`daysBetween(2026-11-01, 2026-12-01) == 30` with no setup.
