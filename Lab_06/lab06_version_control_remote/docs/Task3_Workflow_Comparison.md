# Lab 06 - Task 3: Git Workflow Model Comparison (small student team)

| | **Git Flow** | **GitHub Flow** | **Trunk-based development** |
|---|---|---|---|
| Long-lived branches | `main` (releases) and `develop`, plus `feature/*`, `release/*`, `hotfix/*` | Only `main`; everything else is a short-lived feature branch | Only `main` (the "trunk") |
| How changes arrive | Feature branch into `develop`; release branch into `main` | Feature branch, pull request, review, merge into `main` | Very small commits straight to the trunk, or branches that live for hours |
| Release approach | Planned, versioned releases | Deploy/submit `main` at any time | Continuous; relies on feature flags and strong automated tests |
| Complexity | High: many branch types to remember | Low | Low in structure, but needs discipline and fast CI |
| Code review | At merge into `develop` | Built in through pull requests | Optional; often pair programming or post-commit review |
| Best suited to | Products with scheduled versions and several supported releases | Small teams, web apps, continuous delivery | Mature teams with excellent test automation |

## Fit for a small student team on the LMS project

* **Git Flow** adds more branches (`develop`, `release`, `hotfix`) than a 3-4 person semester project needs; the extra
  overhead causes mistakes.
* **Trunk-based** development needs reliable automated tests and quick CI, and beginners who commit directly to `main`
  can easily break it for everyone.
* **GitHub Flow** gives the right balance: simple, `main` always works, and every change gets a pull-request review,
  which is also what the instructor can inspect in the project defense.

**Recommendation: GitHub Flow.**
