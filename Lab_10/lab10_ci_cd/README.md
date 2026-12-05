
# Software Construction and Development Labs

This repository contains practical lab work for the Library Management System (LMS).

## Lab 10 - Continuous Integration and Deployment (CI/CD)

Maven project `lab10_ci_cd`, using GitHub Actions for automated testing.

### Tasks
- Task 1: CI pipeline using GitHub Actions, JDK 17 and Maven.
- Task 2: Break a test, inspect CI logs and fix the failure.
- Post-lab answers: `docs/POST_LAB_ANSWERS.md`

### Run tests locally

```bash
mvn -B test
```

### Workflow
`.github/workflows/ci.yml`

## Lab 05 - Version Control in Team Environment

Git practice scripts are available in the `scripts/` directory.

- Repository setup
- Branching and merging
- Commit history
- Remote repository

See the `scripts/` directory for practical exercises.

## Important

GitHub Actions runs the Lab 10 Maven tests automatically when code is pushed to the `main` branch.
