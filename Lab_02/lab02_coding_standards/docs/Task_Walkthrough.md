# Lab 02 - Task Walkthrough

## Task 1 - Naming Convention Refactor

Starting point: `docs/before_code/lib_fine.java.txt`.

| Before | After | Why |
|---|---|---|
| class `lib_fine` | `LateFeeCalculator` | Classes use UpperCamelCase and a noun that describes the role. |
| method `f` | `calculateLateFee` | Methods use lowerCamelCase and start with a verb. |
| parameter `d` | `daysLate` | A name should show the meaning, not a letter. |
| parameter `r` | `ratePerDay` | The name also tells the unit. |
| variable `x` | `totalFee` | Describes what is stored. |

Result: `src/main/java/com/hitms/lms/util/LateFeeCalculator.java`. Run `Lab02Demo` to check it
compiles and gives the same answer as the original (`4 * 25.0 = 100.0`).

## Task 2 - Javadoc and Comments

`PriceUtils` (undocumented version in `docs/before_code/PriceUtils_before.java.txt`) now has:

* a class Javadoc,
* a Javadoc on every method with a description, `@param` for each parameter and `@return`,
* one inline comment explaining *why* the percentage is converted to a fraction (in `applyDiscount`).

## Task 3 - Checkstyle Compliance

```
mvn checkstyle:check
```

Typical violations in the "before" version (the exact text appears in your terminal):

* constant `taxrate` does not match the constant naming pattern (should be `TAX_RATE`),
* method name `Apply_Discount` and parameter name `Price` do not follow lowerCamelCase,
* missing space after `,` and around operators / after `if`,
* tab character used for indentation,
* missing Javadoc comments,
* trailing spaces at the end of a line.

After fixing these (the version in `src/`), the check ends with `BUILD SUCCESS` and 0 violations.
You can reproduce the "before" run by temporarily copying the `.txt` contents into `PriceUtils.java`.
