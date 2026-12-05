package com.hitms.lms.demo;

/**
 * Task 1: basic exception handling with try / catch / finally.
 */
public final class ExceptionBasics {

    private ExceptionBasics() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Divides two integers and prints the result, or a friendly message if the denominator is zero.
     *
     * @param numerator the number to divide
     * @param denominator the number to divide by
     */
    public static void safeDivide(int numerator, int denominator) {
        try {
            int result = numerator / denominator;
            System.out.println(numerator + " / " + denominator + " = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Oops! You cannot divide " + numerator + " by zero.");
        } finally {
            // The finally block runs whether or not an exception happened.
            System.out.println("Division attempt finished.");
        }
    }

    /**
     * Converts text to a copy count. {@link NumberFormatException} is an unchecked exception,
     * so the compiler does not force us to catch it, but we do so to keep the program running.
     *
     * @param text the text typed by the user, for example "5"
     * @return the number, or 0 if the text is not a whole number
     */
    public static int parseCopyCount(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            System.out.println("'" + text + "' is not a valid number of copies. Using 0.");
            return 0;
        }
    }
}
