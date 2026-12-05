# Lab 06 - Version Control, Part II (Remote Collaboration)

Maven project `lms_project`: the LMS after the Lab 05 feature branch (`findMemberById`) has been merged.

| Task | Where |
|---|---|
| Task 1 - create and resolve a merge conflict | `scripts/lab06_merge_conflict_setup.sh`, `docs/Task_Walkthrough.md` |
| Task 2 - pull request on GitHub | `docs/Task_Walkthrough.md`, `docs/PULL_REQUEST_TEMPLATE.md` (**needs your GitHub account**) |
| Task 3 - Git Flow vs GitHub Flow vs trunk-based | `docs/Task3_Workflow_Comparison.md` |
| Task 4 - collaboration best-practices plan (4-6 bullets) | `docs/Task4_Team_Best_Practices_Plan.md` |
| Post-lab Q1-Q3 | `docs/POST_LAB_ANSWERS.md` |

## Build and run

```
mvn clean test package
java -cp target/classes com.hitms.lms.Main
```
Output: `expected_output/Main_output.txt` (from a real run).

## Not included (cannot be created for you)

* The Git repository itself, the GitHub remote, the pull request and the reviewer approval.
  The manual asks for a collaborator or a second local clone; you can use `git clone <folder> ../second_clone`
  as the "second developer" if no classmate is available.
