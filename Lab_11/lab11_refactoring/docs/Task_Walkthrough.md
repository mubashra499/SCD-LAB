# Lab 11 - Refactoring: Task Walkthrough

## Task 1 - Identify code smells

The manual's code block was not readable in the PDF, so this is the method it describes (a fine for an overdue item;
the manual's own answer names the literals 5, 0.5 and 20):

```java
public double calculateFine(int daysOverdue) {
    if (daysOverdue <= 5) {
        return 0;
    }
    double fine = (daysOverdue - 5) * 0.5;
    if (fine > 20) {
        fine = 20;
    }
    return fine;
}
```

Smells found:

1. **Magic numbers** `5`, `0.5` and `20`: nothing says that they mean grace period, daily rate and maximum fine,
   and `5` appears twice, so changing one and forgetting the other creates a bug.
2. **One method, three responsibilities:** it checks the grace period, computes the raw fine and applies the cap in one block.

## Task 2 - Extract Method and remove magic numbers

Result: `src/main/java/com/hitms/lms/service/FineCalculator.java`

| Before | After |
|---|---|
| `5` | `GRACE_PERIOD_DAYS = 5` |
| `0.5` | `DAILY_RATE = 0.5` |
| `20` | `MAX_FINE = 20.0` |
| raw fine computed inline | private `computeRawFine(int)` |
| cap `if` inline | private `applyCap(double)` |

`calculateFine` now reads like the rule: "inside the grace period -> 0, otherwise cap the raw fine".

**Behaviour preserved:** the original method is kept as `src/test/java/.../LegacyFineCalculator.java`, and
`FineCalculatorTest.refactoredVersionMatchesTheOriginalForEveryInput` compares both for every value from -10 to 500.
All the tests from Lab 09 are still in this project and must still pass:

```
mvn test
```

(The test suite, 43 tests, was run with a stand-in runner and passed; see `expected_output/Lab11Main_output.txt` for
a real run of the program. Attach your own `mvn test` screenshot.)
