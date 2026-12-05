# Lab 01 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is the difference between software construction and software design within the software development lifecycle?**

Software design decides *how* a system should be structured: its components, classes, interfaces and data flow.
Software construction is the phase that turns that structure into working code through coding, unit testing,
integration and debugging. Design produces the plan; construction produces the runnable software that follows it.

**Q2. Why is version control considered an essential software construction tool even for individual projects?**

Version control records every change with a message, so you can see what changed and why, undo a mistake, and
return to any earlier working version. Branches let you try an idea without risking the working code. It also
works as a backup, and it makes it easy to share or move the project later and to prove incremental progress.

**Q3. Explain the role of a build tool such as Maven, and why isolating and declaring project dependencies matters.**

Maven automates the repeatable steps: compiling, running tests, packaging a JAR, and running plugins such as
Checkstyle. Dependencies are declared in `pom.xml` (for example Jansi), and Maven downloads the exact versions
required. Declaring them means anyone who clones the project gets the same libraries and the same build, without
manually copying JAR files, and version conflicts are visible and controlled rather than hidden.
