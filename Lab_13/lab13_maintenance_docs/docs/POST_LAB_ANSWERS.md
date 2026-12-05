# Lab 13 - Post-Lab Conceptual Review & Critical Analysis

**Q1. Why can an outdated comment be more dangerous than having no comment at all?**

With no comment, a developer knows they must read the code to understand it. An outdated comment gives confident but
wrong information, so the developer trusts it and builds on a false assumption (for example calling a method
expecting a value of 1 when it can be 0), which creates bugs that are hard to find because the documentation seems to
prove the code is right.

**Q2. What belongs in a maintenance guide that would not normally appear in generated API documentation?**

Things that cannot be derived from method signatures: how to set up, build, test and run the project; the project
layout and the reason behind design decisions (why `BookUnavailableException` is checked, why the database is a
Singleton and must be cleared in tests); coding and branching conventions; how to extend the system (add a new item type);
and known limitations. API documentation says *what each method does*; the maintenance guide says *how to work on
the project*.

**Q3. How often should a project's documentation be audited, and what might trigger an audit outside of a fixed schedule?**

A sensible schedule is once per release or sprint (for a semester project, before each milestone and before the defense).
Extra triggers: a refactoring or behaviour change (like changing fine rules or the exception types), a new team member
reporting that the docs were wrong, a failed onboarding, a change of tools or versions (JDK, Maven), or before
publishing a new version of the API documentation.
