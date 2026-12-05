package com.hitms.lms.demo;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Task 4: structured logging with {@link java.util.logging.Logger} instead of System.out.println.
 */
public final class ProgressTask {

    private static final Logger LOGGER = Logger.getLogger(ProgressTask.class.getName());

    private ProgressTask() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Sends all log messages of this class to a file instead of the console.
     *
     * @param fileName the log file to write, for example "app.log"
     * @throws IOException if the file cannot be opened for writing
     */
    public static void configureLogging(String fileName) throws IOException {
        // One line per message: date time LEVEL logger - message
        System.setProperty("java.util.logging.SimpleFormatter.format",
                "%1$tF %1$tT %4$s %3$s - %5$s%6$s%n");
        FileHandler handler = new FileHandler(fileName);
        handler.setFormatter(new SimpleFormatter());
        LOGGER.setUseParentHandlers(false);
        LOGGER.addHandler(handler);
        LOGGER.setLevel(Level.INFO);
    }

    /**
     * Runs the demo process and logs its progress.
     */
    public static void run() {
        LOGGER.info("Starting process...");
        LOGGER.info("Step completed");
        LOGGER.warning("Nothing left to do, finishing early");
        LOGGER.info("Process finished");
    }

    /**
     * Flushes and closes the log file.
     */
    public static void closeLogging() {
        for (Handler handler : LOGGER.getHandlers()) {
            handler.close();
            LOGGER.removeHandler(handler);
        }
    }
}
