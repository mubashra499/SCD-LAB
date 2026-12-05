# Lab 04 - Post-Lab Conceptual Review & Critical Analysis

**Q1. What is the difference between a checked and an unchecked exception in Java, and when would you choose each for the LMS?**

A *checked* exception is a subclass of `Exception` that is not a `RuntimeException`; the compiler forces the caller
to catch it or declare it with `throws`. An *unchecked* exception is a `RuntimeException` (for example
`IllegalArgumentException`, `ArithmeticException`) and the compiler does not force handling. In the LMS,
`BookUnavailableException` is **checked** because running out of copies is a normal, recoverable business situation
that every caller must plan for (show a message, offer to reserve). Programming mistakes such as passing a `null`
book or a negative number of copies are **unchecked** (`IllegalArgumentException`), because the caller should fix the
code rather than catch the error.

**Q2. Why is a `finally` block (or try-with-resources) useful even when an exception is caught successfully?**

A `finally` block runs whether the `try` succeeded, an exception was caught, or another exception escaped. It is the
right place for clean-up that must always happen, such as closing a file, releasing a lock or closing a database
connection (`ProgressTask.closeLogging()` is called from `finally` in `Lab04Main`). Without it, a handled exception could
leave a resource open. Try-with-resources does the same automatically for objects that implement `AutoCloseable`.

**Q3. Explain how stepping through code with a debugger differs from adding print statements, and when each approach is more useful.**

A debugger pauses the running program so you can inspect *all* variables at that moment, step line by line, and
change what you look at without editing or recompiling the code. Print statements record only what you decided to
print beforehand, must be added and removed by hand, and clutter output. The debugger is better for finding a logic
bug in a few lines (like `maxValue` staying 0) or when you do not know which value is wrong. Prints (or better,
logging) are more useful when you need a record over time, in a long-running or multi-threaded program, on a server
where you cannot attach a debugger, or when the problem only happens occasionally.
