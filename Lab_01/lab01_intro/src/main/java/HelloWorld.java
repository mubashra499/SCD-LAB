/**
 * Prints a greeting for Lab 01 of SEC321L.
 */
public class HelloWorld {

    /** Default student name. Replace it with your own name (or pass it as an argument). */
    private static final String DEFAULT_NAME = "Your Name";

    /**
     * Program entry point.
     *
     * @param args optional: your name as the first argument
     */
    public static void main(String[] args) {
        String studentName = DEFAULT_NAME;
        if (args.length > 0) {
            studentName = args[0];
        }
        System.out.println("Hello, Software Construction!");
        System.out.println("Student: " + studentName);
    }
}
