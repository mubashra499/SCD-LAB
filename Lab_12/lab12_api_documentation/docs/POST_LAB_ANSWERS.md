# Lab 12 - Post-Lab Conceptual Review & Critical Analysis

**Q1. Why is `@throws` documentation particularly important for a checked exception like `BookUnavailableException`?**

A checked exception is part of the method's signature: the compiler forces every caller to catch it or declare it.
`@throws BookUnavailableException if the title is not in the catalogue or has no copies left` tells callers exactly
*when* it happens, so they can decide how to react (show a message, offer a reservation) instead of discovering it by
reading the code or by crashes. It appears in the generated documentation next to the method, and documents the
contract that tests such as `assertThrows` verify.

**Q2. Who is the intended audience for generated Javadoc, as opposed to a user manual?**

Generated Javadoc is for **developers**: people who will call, test, extend or maintain the classes and need to know
what each class and method does, its parameters, return values and exceptions. A user manual is for **end users**
(librarians) who operate the finished program and need tasks, commands and expected results, without any knowledge of
the code.

**Q3. What happens to the generated documentation if a method's Javadoc is missing or out of date?**

The `javadoc` tool only publishes what is written: a method without a comment appears with no description (and
doclint/Checkstyle report warnings), so developers do not know how to use it. If the comment is outdated, the generated
page confidently shows wrong information (wrong parameters, wrong exceptions), which is worse than nothing because
readers trust it. Documentation must therefore be updated whenever the code changes and checked as part of the build.
