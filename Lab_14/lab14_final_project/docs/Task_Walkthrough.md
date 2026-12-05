# Lab 14 - Final Integration Check and Project Defense

## Task 1 - Final integration check (from a fresh clone)

1. Push this project to your GitHub repository (see Labs 5 and 10).
2. Run `bash scripts/fresh_clone_check.sh <your-repo-url>`. It clones the repository into a temporary folder, runs
   `mvn -B clean test package`, then runs the application from the JAR. Or do it by hand:

```
git clone <your-repo-url> lms_fresh
cd lms_fresh
mvn clean test package
java -jar target/LibraryManagementSystem-1.0.0.jar
```
3. Confirm: build succeeds, **all 43 tests pass**, and the program output matches `expected_output/Main_output.txt`.

I verified the program output and the 43 tests on the source in this folder. The *fresh clone from your GitHub repository*
and the real Maven run can only be done by you.

## Task 2 - Demonstration and project defense

Live demo script (`java -jar target/LibraryManagementSystem-1.0.0.jar` shows all three parts):

| Required demonstration | Output section |
|---|---|
| adding a book | "1. Adding items" |
| issuing / returning a book (and a refused issue) | "2. Issuing and returning" |
| triggering an overdue notification | "3. Overdue notification" |

Version-control evidence to show: `git log --oneline --graph` and the GitHub **Pull requests** page (Labs 5, 6 and 10).
These come from your repository; nothing here replaces them.

Viva preparation (design decisions and likely questions): `docs/VIVA_PREPARATION.md`.
