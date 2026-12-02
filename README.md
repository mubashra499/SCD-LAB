# Lab 10 - Continuous Integration and Deployment (CI/CD)

Maven project `lab10_ci_cd`: the tested LMS from Lab 09 plus a GitHub Actions workflow.

| Task | Where |
|---|---|
| Task 1 - pipeline (`on: push`, JDK 17, `mvn -B test`) | `.github/workflows/ci.yml`, explained in `docs/Task_Walkthrough.md` |
| Task 2 - break a test, read the logs, fix | `docs/Task_Walkthrough.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Run locally (same command as CI)

```
mvn -B test
```

## What you must do yourself

Push this project to a GitHub repository (as its root), then follow Task 1 and Task 2. The green/red runs, the
screenshots and the repository link can only come from your account, so they are **not** included.
