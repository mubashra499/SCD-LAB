# Lab 06 - Task 4: Team Collaboration Best-Practices Plan (LMS project)

1. **Workflow:** we use GitHub Flow. `main` always builds and passes tests; nobody commits directly to `main`.
2. **Branches:** one short-lived branch per task, named `feature/<what>` or `fix/<what>` (for example
   `feature/add-member-lookup`), deleted after merging.
3. **Commits:** small, focused commits with clear messages in the form `type: summary` (`feat:`, `fix:`, `docs:`,
   `test:`, `refactor:`, `chore:`), written in the present tense.
4. **Pull requests:** every change goes through a pull request with a short description and at least one teammate's
   review before merging; the author does not merge their own PR without approval.
5. **Quality gate:** before opening a PR run `mvn clean test package` and `mvn checkstyle:check`; once CI exists (Lab 10)
   the PR may only merge when the pipeline is green.
6. **Staying in sync / conflicts:** run `git pull` on `main` before starting a task, rebase or merge `main` into your
   branch often, and resolve merge conflicts by talking to the teammate who changed the same lines.
