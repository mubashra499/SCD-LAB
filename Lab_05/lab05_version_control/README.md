# Lab 05 - Version Control, Part I (Git Fundamentals)

This folder is the Maven project `lms_project`: the Library Management System as it stands after Labs 1-4.
It is the project you put under Git in this lab.

| Task | Where |
|---|---|
| Task 1 - `git init`, `.gitignore`, first commit | `docs/Task_Walkthrough.md`, `.gitignore` |
| Task 2 - branch `feature/add-member-lookup`, merge | `docs/Task_Walkthrough.md`, `scripts/member_lookup_method.txt` |
| Task 3 - three commits + `git log --oneline` | `docs/Task_Walkthrough.md`, `scripts/lab05_git_walkthrough.sh` |
| Task 4 - GitHub remote and push | `docs/Task_Walkthrough.md` (**you** must do this with your account) |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Build and run the code

```
mvn clean test package
java -cp target/classes com.hitms.lms.Main
```
Output: `expected_output/Main_output.txt` (from a real run).

## Important

No `.git` folder is included, because a repository must be created on **your** computer with **your** name and
email for the history to count as your work. Follow `docs/Task_Walkthrough.md`.
