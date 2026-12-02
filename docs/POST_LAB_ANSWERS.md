# Lab 10 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What problem does continuous integration solve for a team working on the same codebase?**

When several people work on separate branches for days, their changes can clash or break each other, and the
problems appear late and are expensive to untangle ("integration hell"). Continuous integration builds and tests
every push automatically on a clean machine, so broken builds, failing tests and "works on my computer" problems are
found within minutes, by the commit that caused them. It keeps the shared branch always buildable and gives the team
fast, objective feedback.

**Q2. Why is it useful to run the exact same `mvn test` command both locally and in CI?**

If both run the same command, a result you see on your computer predicts the CI result, so you can fix problems
before pushing. When CI fails, you can reproduce the failure locally with the same command and debug it with your IDE
instead of guessing. It also avoids a separate, drifting set of CI-only scripts and keeps the build defined in one
place (`pom.xml`).

**Q3. What would you add to this pipeline to move from continuous integration to continuous deployment?**

Add steps that run only when the build and tests have succeeded: package the application (`mvn -B package` to build the
JAR), publish it as an artifact or release (for example `actions/upload-artifact` or a GitHub Release), and deploy it
to a server or container platform using stored secrets (credentials in GitHub Secrets). Typically this is a second job
with `needs: build-and-test`, limited to the `main` branch, often with an approval gate for production.
