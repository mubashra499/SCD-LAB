# Lab 01 - Introduction to Software Construction & Tools

Maven project `lab01_intro` (JDK 17+, Maven 3.8+).

## Contents

| Task | Where |
|---|---|
| Task 1 - `HelloWorld` | `src/main/java/HelloWorld.java` |
| Task 2 - tool comparison | `docs/Task2_Tool_Comparison.md` |
| Task 3 - Jansi `Colors` | `src/main/java/Colors.java` and the dependency in `pom.xml` |
| Task 4 - Checkstyle | `checkstyle.xml`, `docs/Task4_Checkstyle_Walkthrough.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## How to run

Task 1 - compile and run from the terminal (no Maven needed):

```
cd src/main/java
javac HelloWorld.java
java HelloWorld "Your Name"
```

Task 3 - needs Maven to download Jansi (internet required the first time):

```
mvn compile exec:java -Dexec.mainClass=Colors
```

Task 4 - linter:

```
mvn checkstyle:check
```

Whole build: `mvn clean test package`.

## Before you submit

* Put your real name in the `HelloWorld` run (`java HelloWorld "Your Name"`) or edit `DEFAULT_NAME`.
* Attach your own screenshots (Tasks 1, 3, 4) in the manual's "Practical Output" box.
* `expected_output/` holds the output of `HelloWorld`, produced by actually running it.
  `Colors` prints the same text in green; that cannot be shown in a text file.
