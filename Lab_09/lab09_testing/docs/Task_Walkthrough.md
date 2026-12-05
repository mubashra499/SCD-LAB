# Lab 09 - Testing: Task Walkthrough

JUnit 5 (Jupiter) is a test-scoped dependency in `pom.xml`. Test classes are in `src/test/java`, mirroring the packages
of `src/main/java`; names end in `Test` so Maven Surefire finds them automatically.

## Task 1 - Writing unit tests for `LibraryService` (`addBook`, `issueBook`, `returnBook`)

`service/LibraryServiceTest.java`, section "normal behaviour":

| Test | What it checks |
|---|---|
| `addBookIncreasesCatalogueSize` | catalogue grows from 1 to 2 titles |
| `findItemByTitleIgnoresCase` | search is case-insensitive |
| `issueBookReducesAvailableCopies` | 3 copies: issue returns 2, then 1 |
| `returnBookIncreasesAvailableCopies` | issue then return gives back 3 |
| `issueLastCopyLeavesZeroAvailable` | last copy leaves 0 and does not throw |
| `serviceWorksWithAnyItemType` | a DVD behaves like a book (polymorphism) |
| `registerMemberAndFindById` | member registration and lookup (`findMemberById`) |

Assertions used: `assertEquals`, `assertTrue`. A `@BeforeEach` method builds a fresh `LibraryService` so tests cannot
influence each other.

## Task 2 - Edge cases and running the suite

| Edge case | Test | Expected |
|---|---|---|
| issue a book with **zero copies** | `issueBookWithZeroCopiesThrowsBookUnavailableException` | `BookUnavailableException` ("No copies...") |
| issue a book that **does not exist** | `issueBookThatDoesNotExistThrowsBookUnavailableException` | `BookUnavailableException` ("not in the catalogue") |
| failed issue must not change state | `failedIssueDoesNotChangeCopyCount` | count still correct afterwards |
| return an unknown title | `returnBookThatDoesNotExistThrowsIllegalArgumentException` | `IllegalArgumentException` |
| return when every copy is on the shelf | `returnBookWhenAllCopiesAreOnShelfThrowsIllegalStateException` | `IllegalStateException` |
| duplicate title, different case | `addingSameTitleTwiceIsRejectedEvenWithDifferentCase` | `IllegalArgumentException` |
| `null` item / duplicate member id | `addNullItemIsRejected`, `duplicateMemberIdIsRejected` | `IllegalArgumentException` |

Exceptions are verified with `assertThrows(SomeException.class, () -> ...)`.

Tests for the other classes (hierarchy, Factory, Singleton, Observer, `LibraryUtils`) are in the sibling packages.

**Run the suite:**

```
mvn test
```

Read the report in the terminal (and in `target/surefire-reports/`). To see a failure: temporarily change an expected value
(for example `assertEquals(2, ...)` to `assertEquals(5, ...)`), run `mvn test`, read the message
`expected: <5> but was: <2>`, then fix it back. (Lab 10 repeats this in CI.)

**Defects found while writing the tests:** none in this code base; the edge-case tests all passed on the first run.
If you change the code (e.g. let `returnBook` exceed the total copies) a test will fail and show the defect.

> Evidence to attach yourself: screenshot of `mvn test` with `BUILD SUCCESS`. See `expected_output/test_run_summary.md`.
