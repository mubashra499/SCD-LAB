#!/usr/bin/env bash
# Lab 06 Task 1 - creates a merge conflict on purpose.
# Prerequisite: this folder is a Git repository on branch main with everything committed
# (git init / git add . / git commit, as in Lab 05).
#     bash scripts/lab06_merge_conflict_setup.sh
set -e

FILE=src/main/java/com/hitms/lms/service/LibraryService.java
OLD='        // Returns: int, the number of copies still available after this issue.'

if [ -n "$(git status --porcelain)" ]; then
  echo "Commit or stash your changes first (git status must be clean)."; exit 1
fi
if ! grep -qF "$OLD" "$FILE"; then
  echo "The comment line in issueBook() was not found; it may already be changed."; exit 1
fi
START=$(git rev-parse HEAD)

echo "### Branch A: change the return-type comment one way"
git checkout -b branch-a "$START"
sed -i.bak 's|// Returns: int, the number of copies still available after this issue.|// Returns: remaining copies (int) after the issue.|' "$FILE"
rm -f "$FILE.bak"
git commit -am "docs: shorten return comment in issueBook (branch A)"

echo "### Branch B: change the SAME line differently, starting from the same commit"
git checkout -b branch-b "$START"
sed -i.bak 's|// Returns: int, the number of copies still available after this issue.|// Returns: the updated available-copy count as an int.|' "$FILE"
rm -f "$FILE.bak"
git commit -am "docs: reword return comment in issueBook (branch B)"

echo "### Merge branch B into branch A -> conflict expected"
git checkout branch-a
set +e
git merge branch-b
set -e
echo
echo "----- Conflict is now in $FILE -----"
git status --short
grep -n -A4 '<<<<<<<' "$FILE" || true
echo
echo "Now resolve it BY HAND - see docs/Task_Walkthrough.md (Task 1, steps 4-6)."
