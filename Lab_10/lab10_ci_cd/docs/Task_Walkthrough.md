# Lab 10 - CI/CD with GitHub Actions: Task Walkthrough

A GitHub account and a repository are required. Nothing here can run without them, so **none of the CI results
are included**: the pipeline file is provided, and the run has to happen on your repository.

## Task 1 - Pipeline configuration

The workflow file is `.github/workflows/ci.yml` (already created):

| Part | Meaning |
|---|---|
| `on: push: branches: [ main ]` | trigger: every push to `main` |
| `runs-on: ubuntu-latest` | GitHub's cloud virtual machine |
| `actions/checkout@v4` | downloads your code onto the runner |
| `actions/setup-java@v4` with `java-version: '17'` | installs JDK 17 (Temurin) and caches the Maven downloads |
| `run: mvn -B test` | compiles and runs the JUnit tests in batch mode (`-B`: no interactive output) |

Steps:

1. Make sure this project is the **root** of your Git repository (the `.github` folder must be in the root of the
   repository). If your repository is one level higher, move `.github` there and add `working-directory: <this folder>`
   to the `run:` step.
2. Commit and push to `main`:

```
git add .github/workflows/ci.yml
git commit -m "ci: add GitHub Actions workflow"
git push origin main
```
3. Open the **Actions** tab of the repository. The workflow "Java CI" should appear, run, and show a green check.

## Task 2 - Handling a failed build

1. Break a test on purpose. In `src/test/java/com/hitms/lms/service/LibraryServiceTest.java`, in
   `issueBookReducesAvailableCopies`, change the expected value:

```java
assertEquals(5, service.issueBook("Clean Code"));   // was 2
```
2. `git commit -am "test: break a test on purpose"` and `git push`.
3. In **Actions** the run turns red. Open it, expand the *Build and run the tests* step, and find the lines
   (wording typical of JUnit 5):

```
[ERROR] Failures:
[ERROR]   LibraryServiceTest.issueBookReducesAvailableCopies:... expected: <5> but was: <2>
```

   This identifies the assertion that failed and the actual value (`2`).
4. Fix it (change `5` back to `2`), commit and push again. The pipeline turns green.

> Evidence to attach yourself: screenshots of the green run, the red run with the failing log lines, and the green run
> after the fix (plus the repository link). They cannot be produced without your GitHub account.

## Optional: reproduce the CI command locally

CI runs exactly `mvn -B test`. Run the same command on your computer first; if it passes locally it should pass in CI.
