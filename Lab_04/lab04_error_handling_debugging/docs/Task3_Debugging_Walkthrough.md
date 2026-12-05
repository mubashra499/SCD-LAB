# Lab 04 - Task 3: Debugging Practice (step-by-step)

Buggy code: `demo/BuggyMaxFinder.java`. Fixed code: `demo/MaxFinder.java`.

## How to debug it in IntelliJ IDEA or VS Code

1. Open `BuggyMaxFinder.java` and click in the left margin on the line `for (int number : numbers) {` to set a **breakpoint**.
2. In `Lab04Main`, start the program with **Debug** (bug icon / Run and Debug), not Run.
3. When execution stops at the breakpoint, add `maxValue` and `number` to the **Watch / Variables** panel.
4. Press **Step Over** (F8 in IntelliJ, F10 in VS Code) repeatedly and write down the values.

## What you will see for `findMax({-5, -2, -9})`

| Iteration | `number` | `number > maxValue`? | `maxValue` afterwards |
|---|---|---|---|
| start | - | - | 0 |
| 1 | -5 | -5 > 0 is false | 0 |
| 2 | -2 | -2 > 0 is false | 0 |
| 3 | -9 | -9 > 0 is false | 0 |

The method returns **0**, which is not even in the array.

## Why starting at 0 is the bug

`maxValue` starts at 0, and every number in `{-5, -2, -9}` is smaller than 0, so the `if` is never true and
`maxValue` never changes. The starting value must be an element of the array.

## The fix

```java
int maxValue = numbers[0];   // start from the first element instead of 0
```

With the fix the same walk-through gives `-5`, then `-2` (becomes the max), then stays `-2`, so the result is **-2**.
`Lab04Main` prints both results so you can compare (`0` buggy, `-2` fixed).
An empty array now throws `IllegalArgumentException`, because there is no "largest" value.

> Evidence to attach yourself: a screenshot of the debugger stopped at the breakpoint with the Variables/Watch panel visible.
