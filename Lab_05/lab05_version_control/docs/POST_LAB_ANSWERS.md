# Lab 05 - Post-Lab Conceptual Review & Critical Analysis

**Q1. Why is a `.gitignore` file important for a Java/Maven project under version control?**

Maven creates a `target/` folder with compiled `.class` files and JARs, and IDEs create their own metadata
(`.idea/`, `*.iml`, `.settings/`, `.classpath`). These files can be regenerated, are different on every computer,
and are often large, so tracking them bloats the repository, creates pointless merge conflicts and can overwrite a
teammate's IDE settings. `.gitignore` tells Git never to track them, so the repository contains only the source code,
`pom.xml` and documentation.

**Q2. Explain the difference between `git add` and `git commit`.**

`git add` copies the current state of chosen files into the **staging area** (the index): it selects what will be in
the next snapshot. `git commit` then takes everything in the staging area and records it permanently in the repository
history as a snapshot with a message, author and unique hash. Staging lets you build a commit from only the related
changes even if you edited several files.

**Q3. What is the practical benefit of creating a feature branch instead of committing directly to `main`?**

`main` stays stable and always builds. Work in progress happens on the branch (for example
`feature/add-member-lookup`), so a half-finished or broken change cannot affect teammates or a release. The branch can
be reviewed (pull request), tested, and either merged when ready or thrown away, and several people can work on
different features in parallel.
