# Lab 04 - Task 4: Logging Instead of println

**Before** (progress reported with `System.out.println`):

```java
public class ProgressTask {
    public static void run() {
        System.out.println("Starting process...");
        System.out.println("Step completed");
    }
}
```

**After:** `demo/ProgressTask.java` uses `java.util.logging.Logger`:

* `LOGGER.info("Starting process...")` replaces the `println` calls, and `LOGGER.warning(...)` shows a different level.
* `configureLogging("app.log")` adds a `FileHandler`, so the messages are written to the file **app.log**
  (created in the folder you run the program from) and `setUseParentHandlers(false)` keeps them off the console.
* `closeLogging()` closes the file so everything is flushed.

Why it is better than `println`: every message has a timestamp, a level (INFO, WARNING, SEVERE...) and the logger
name; levels can be switched off in production; and the destination (file, console) can change without changing the
calling code.

A sample of what `app.log` looks like is in `expected_output/app.log.sample.txt` (from a real run; the timestamps will
be different on your computer).
