# Lab 11 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is a magic number, and why does replacing it with a named constant improve maintainability?**

A magic number is an unexplained literal value in the code (like `5`, `0.5`, `20` in the fine method). Readers cannot
tell what it means, and if the same value is used in several places every copy must be found and changed. A named
constant (`GRACE_PERIOD_DAYS`) documents the meaning, is changed in exactly one place, and lets the compiler and
the IDE find every use.

**Q2. How does the Extract Method refactoring improve the single-responsibility of a class?**

Extract Method moves a block of code into its own well-named method. A long method that did three jobs becomes
short methods that each do one (`computeRawFine`, `applyCap`), so each has a clear name, can be understood and tested
separately, and can change independently (for example a new cap rule touches only `applyCap`). The class as a whole
then reads as a set of small, focused responsibilities.

**Q3. Why is having an automated test suite important before undertaking a refactor?**

Refactoring must not change behaviour, and a test suite is the fast, repeatable way to prove it. After every small
change you run the tests: green means behaviour is preserved, red shows immediately which change broke something. Without
tests you would have to re-check everything by hand and risk introducing bugs unnoticed. Here the old method is
even compared with the new one over hundreds of inputs.
