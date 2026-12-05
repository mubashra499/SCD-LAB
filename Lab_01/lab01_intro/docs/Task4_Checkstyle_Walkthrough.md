# Lab 01 - Task 4: Trying Out a Linter (Checkstyle)

All commands are run from the `lab01_intro` folder.

## Step 1 - Run Checkstyle on the clean file

```
mvn checkstyle:check
```

`HelloWorld.java` was written to follow the rules in `checkstyle.xml`, so the expected result is
`BUILD SUCCESS` with no violations. (`Colors.java` is checked as well and is also clean.)

## Step 2 - Add two deliberate style mistakes

Open `src/main/java/HelloWorld.java` and make these two small changes:

1. Add **a trailing space** at the end of the line `public class HelloWorld {`
2. Replace `if (args.length > 0) {` with `if(args.length > 0) {` (missing space after `if`)

(The file `docs/HelloWorld_with_style_errors.java.txt` shows the whole file with these mistakes.)

## Step 3 - Run the check again

```
mvn checkstyle:check
```

Checkstyle now reports warnings, one for the trailing space ("Line has trailing spaces.") and one for the
missing whitespace after `if` (a `WhitespaceAfter` warning), and the build ends with `BUILD FAILURE`.
Exact wording and line numbers will appear in **your** terminal.

## Step 4 - Fix and re-check

Remove the trailing space, restore `if (`, then run `mvn checkstyle:check` again. It ends with
`BUILD SUCCESS`, which means the file is clean.

> Evidence to attach yourself: a screenshot of Step 3 (warnings) and Step 4 (BUILD SUCCESS).
