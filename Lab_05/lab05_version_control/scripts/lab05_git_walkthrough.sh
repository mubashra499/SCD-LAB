#!/usr/bin/env bash
# Lab 05 - Git fundamentals, Tasks 1-3 as ONE script (Task 4 needs your GitHub account).
# Run from the project folder (the one that contains pom.xml) in a terminal or Git Bash:
#     bash scripts/lab05_git_walkthrough.sh
# It is optional: the same commands are listed one by one in docs/Task_Walkthrough.md.
set -e

if [ ! -f pom.xml ]; then
  echo "Run this script from the project folder that contains pom.xml"; exit 1
fi
if [ -z "$(git config user.name)" ] || [ -z "$(git config user.email)" ]; then
  echo "Set your identity first:"
  echo "  git config --global user.name  \"Your Name\""
  echo "  git config --global user.email \"you@example.com\""
  exit 1
fi
if [ -d .git ]; then
  echo "This folder is already a Git repository. Stop here, or run the commands manually."; exit 1
fi

echo "### Task 1: git init, .gitignore, first commit"
git init
git branch -M main
cat .gitignore            # already contains target/, *.class, .idea/, *.iml
git add .
git status --short
git commit -m "chore: initial commit of LMS project (Labs 1-4)"

echo "### Task 2: feature branch with one new method, then merge"
git checkout -b feature/add-member-lookup
SERVICE=src/main/java/com/hitms/lms/service/LibraryService.java
LINE=$(grep -n "private static String keyFor" "$SERVICE" | cut -d: -f1)
head -n $((LINE - 1)) "$SERVICE"  > "$SERVICE.new"
cat scripts/member_lookup_method.txt >> "$SERVICE.new"
tail -n +"$LINE" "$SERVICE"       >> "$SERVICE.new"
mv "$SERVICE.new" "$SERVICE"
git add "$SERVICE"
git commit -m "feat: add findMemberById to LibraryService"
git checkout main
git merge --no-ff feature/add-member-lookup -m "Merge branch 'feature/add-member-lookup' into main"

echo "### Task 3: more commits and history"
printf "# Project notes\n\nLibrary Management System for SEC321L.\n" > NOTES.md
git add NOTES.md
git commit -m "docs: add project notes"
git log --oneline

echo
echo "### Task 4 (you must do this part): create an empty repository on github.com, then run:"
echo "  git remote add origin https://github.com/<your-username>/<your-repo>.git"
echo "  git push -u origin main"
echo "  # change something small, then:"
echo "  git add . && git commit -m \"docs: small update\" && git push"
