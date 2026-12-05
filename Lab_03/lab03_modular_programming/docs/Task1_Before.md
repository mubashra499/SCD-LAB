# Lab 03 - Task 1: the starting code

The manual's code block was not readable in the PDF, so this is the "single block" the task describes:
it calculates the average of an array of scores **and** prints it.

```java
public class Report {
    public static void main(String[] args) {
        int[] scores = {80, 90, 70, 100};
        int total = 0;
        for (int score : scores) {
            total += score;
        }
        double average = (double) total / scores.length;
        System.out.println("Average score: " + average);
    }
}
```

**After:** `com.hitms.lms.demo.ScoreReport` has `calculateAverage(int[] scores)`, which only calculates and returns a
value, and `printReport(int[] scores)`, which calls it and prints. Each method now does one job (Single
Responsibility Principle at method level), so `calculateAverage` can be reused and tested without printing.
