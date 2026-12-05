#!/usr/bin/env bash
# Lab 14 Task 1 - confirm the project builds and passes its tests from a FRESH clone.
#     bash scripts/fresh_clone_check.sh https://github.com/<your-username>/<your-repo>.git
set -e
REPO_URL="$1"
if [ -z "$REPO_URL" ]; then
  echo "Usage: bash scripts/fresh_clone_check.sh <repository-url>"; exit 1
fi
WORK=$(mktemp -d)
echo "Cloning into $WORK ..."
git clone "$REPO_URL" "$WORK/lms"
cd "$WORK/lms"
mvn -B clean test package
echo "--- running the application from the JAR ---"
java -jar target/LibraryManagementSystem-1.0.0.jar
echo "Fresh-clone check finished: build, tests and run succeeded."
