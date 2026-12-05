# Lab 05 - Git Fundamentals: Task Walkthrough

Project: this folder (`lms_project`, artifact id in `pom.xml`). Needs Git installed. Commands work in Git Bash,
PowerShell or a Linux/macOS terminal. A script that runs Tasks 1-3 at once is in `scripts/lab05_git_walkthrough.sh`.

## Task 1 - Repository setup and first commit

```
git config --global user.name  "Your Name"
git config --global user.email "you@example.com"
git init
git branch -M main
```

`.gitignore` is already provided and ignores `target/`, `*.class`, `.idea/`, `*.iml` (plus other IDE files and logs).

```
git add .
git status
git commit -m "chore: initial commit of LMS project (Labs 1-4)"
```

## Task 2 - Branching practice

```
git checkout -b feature/add-member-lookup
```

Add this method to `src/main/java/com/hitms/lms/service/LibraryService.java` (text in
`scripts/member_lookup_method.txt`):

```java
    public Optional<Member> findMemberById(String memberId) {
        return Optional.ofNullable(members.get(memberId));
    }
```

```
git add src/main/java/com/hitms/lms/service/LibraryService.java
git commit -m "feat: add findMemberById to LibraryService"
git checkout main
git merge --no-ff feature/add-member-lookup
```

## Task 3 - Commit history

Make at least three commits (initial, feature, merge and any later change count). Then:

```
git log --oneline
```

Paste your output in the manual. `expected_output/git_log_example.txt` shows what the output looks like when the script is run
(the hashes will be different on your computer).

## Task 4 - Remote repository (needs your GitHub account)

1. On github.com click **New repository**, name it (for example `lms_project`), leave it empty (no README), create it.
2. Connect and push:

```
git remote add origin https://github.com/<your-username>/lms_project.git
git push -u origin main
```
3. Edit a file slightly, then `git add .`, `git commit -m "docs: small update"`, `git push`.
4. Open the repository page on GitHub and confirm all commits appear under **Commits**.

> Evidence to attach yourself: the `git log --oneline` output and a screenshot of the GitHub commit list.
> No GitHub link is included here because it can only be created with your account.
