# Lab 12 - Software Documentation I: User Manuals & API Documentation

## Task 1 - Completing Javadoc comments for `LibraryService`

Every public member of `service/LibraryService.java` has a summary sentence, `@param` for every parameter, `@return`
for every non-void method and `@throws` for every exception the method documents. Review table:

| Method | @param | @return | @throws |
|---|---|---|---|
| `LibraryService()` | - | - | - |
| `addItem(LibraryItem)` | item | - | `IllegalArgumentException` (null / duplicate title) |
| `addBook(Book)` | book | - | `IllegalArgumentException` |
| `findItemByTitle(String)` | title | Optional item | - |
| `issueBook(String)` | title | copies left | **`BookUnavailableException`** (checked) |
| `returnBook(String)` | title | copies now available | `IllegalArgumentException`, `IllegalStateException` |
| `registerMember(Member)` | member | - | `IllegalArgumentException` |
| `findMemberById(String)` | memberId | Optional member | - |
| `getItemCount()`, `getMemberCount()` | - | count | - |
| `getItems()` | - | unmodifiable list | - |

The other classes (`LibraryItem`, `Book`, `DVD`, `Magazine`, `Member`, `Loan`, `LibraryDatabase`, `FineCalculator`, ...) are
documented the same way, and every package has a `package-info.java` that gives the generated site a package summary.
`mvn checkstyle:check` (Javadoc rules in `checkstyle.xml`) reports any public method or type that is missing a comment.

## Task 2 - Generating the HTML API documentation

```
mvn javadoc:javadoc
```

Open `target/site/apidocs/index.html` in a browser. Check that:

* each package has the summary from `package-info.java`;
* `LibraryService.issueBook` shows **Parameters**, **Returns** and **Throws: BookUnavailableException**;
* `getLoanPeriodDays()` is listed as abstract in `LibraryItem` and specified by the subclasses.

`pom.xml` configures `maven-javadoc-plugin` with `doclint=all`, so malformed tags are reported as warnings.
As an extra check, the JDK `javadoc` tool was run on this source code with `-Xdoclint:all`; it generated the site
with **no warnings or errors**. (The Maven run itself still has to be done by you for the screenshot.)

## User manual vs API documentation (learning outcome)

| | End-user documentation | API documentation |
|---|---|---|
| Audience | librarians who operate the program | developers who call or extend the code |
| Describes | tasks, menus/commands, expected results | classes, methods, parameters, exceptions |
| Created from | written by hand: see `USER_MANUAL.md` | generated from Javadoc by the `javadoc` tool |
