# Lab 06 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What causes a Git merge conflict, and what must a developer do to resolve one?**

A conflict happens when two branches change the same lines of the same file (or one deletes a file the other edits)
and Git cannot decide which version is correct. Git stops the merge and writes `<<<<<<<`, `=======` and `>>>>>>>`
markers into the file. The developer opens the file, decides what the correct combined content should be (often after
talking to the other author), removes the markers, saves, runs the build and tests, stages the file with `git add` and
completes the merge with `git commit`.

**Q2. Why is reviewing a pull request before merging valuable, even for a small team?**

A second person catches bugs, style problems and misunderstandings before they reach `main`, and automated checks
(tests, Checkstyle, CI) run on the proposed change. It spreads knowledge of the code, creates a written record of
why a change was made, and keeps `main` stable. Even in a team of three, the author is often too close to their own
code to see its mistakes.

**Q3. Which Git workflow model would you recommend for the LMS project, and why?**

GitHub Flow. It has only one permanent branch (`main`) plus short feature branches and pull requests, so it is easy to
learn and fits a small team and a semester project. It still gives code review and a stable `main`, and it pairs
naturally with the CI pipeline in Lab 10. Git Flow is too heavy for this size of team, and trunk-based development
needs more test automation and discipline than a student team usually has. (See `Task3_Workflow_Comparison.md`.)
