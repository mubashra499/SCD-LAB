import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

/**
 * Prints the Lab 01 greeting in colour using the Jansi library.
 */
public final class Colors {

    private Colors() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Program entry point.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        // Enable ANSI colour support (needed on older Windows consoles).
        AnsiConsole.systemInstall();
        try {
            System.out.println(Ansi.ansi()
                    .fg(Ansi.Color.GREEN)
                    .a("Hello, Software Construction!")
                    .reset());
        } finally {
            // Always restore the console, even if printing fails.
            AnsiConsole.systemUninstall();
        }
    }
}
