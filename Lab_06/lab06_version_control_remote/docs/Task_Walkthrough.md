# Lab 06 - Remote Collaboration: Task Walkthrough

Start with this folder as a Git repository on `main` with everything committed
(`git init`, `git add .`, `git commit -m "..."` - as in Lab 05). Needs a GitHub account for Task 2.

## Task 1 - Simulate and resolve a merge conflict

Automatic set-up (creates two branches that change the **same line** of `issueBook()` in `LibraryService.java`
differently, then merges B into A):

```
bash scripts/lab06_merge_conflict_setup.sh
```

Manual equivalent:

```
git checkout -b branch-a                      # from the starting commit
# edit the comment line above "return book.getAvailableCopies();" in issueBook(), e.g.
#   // Returns: remaining copies (int) after the issue.
git commit -am "docs: shorten return comment (branch A)"

git checkout main
git checkout -b branch-b                      # from the SAME starting commit
# change the same line differently, e.g.
#   // Returns: the updated available-copy count as an int.
git commit -am "docs: reword return comment (branch B)"

git checkout branch-a
git merge branch-b                            # CONFLICT
```

Resolve by hand:

4. `git status` shows `both modified: LibraryService.java`. Open the file; Git marks the problem like this:

```
<<<<<<< HEAD
        // Returns: remaining copies (int) after the issue.
=======
        // Returns: the updated available-copy count as an int.
>>>>>>> branch-b
```
5. Decide the correct final text, keep **only** that, and delete the three marker lines. For example:
   `// Returns: int, the remaining copies after the issue (the updated available count).`
   The logic line `return book.getAvailableCopies();` must stay exactly once.
6. Finish the merge:

```
git add src/main/java/com/hitms/lms/service/LibraryService.java
git commit -m "Merge branch-b into branch-a (resolve comment conflict)"
mvn clean test package          # confirm the project still builds
git log --oneline --graph
```

(This was tested: the script creates the conflict, and after the edit above the code compiles and the history shows
the two branches joining.)

## Task 2 - Pull request workflow (GitHub account required)

1. Create the repo on GitHub and push `main` (see Lab 05, Task 4).
2. Create a feature branch with one small change and push it:

```
git checkout -b feature/improve-main-output
# edit Main.java a little
git commit -am "feat: clearer demo output"
git push -u origin feature/improve-main-output
```
3. On GitHub click **Compare & pull request**, base = `main`. Write a short description (a template is in
   `docs/PULL_REQUEST_TEMPLATE.md`) and request a review from a classmate or the instructor under **Reviewers**.
4. When the reviewer approves, click **Merge pull request**, then **Delete branch**.
5. Update your local copy: `git checkout main`, `git pull`, `git branch -d feature/improve-main-output`.

> Evidence to attach yourself: screenshot of the pull request showing the review and the merged state.
> A pull request cannot be created without your GitHub account, so none is included here.

## Task 3 and Task 4

* Workflow model comparison: `docs/Task3_Workflow_Comparison.md`
* Team collaboration plan: `docs/Task4_Team_Best_Practices_Plan.md`
