package com.happytesting.utils;

import java.io.IOException;
import java.util.logging.*;

public class LoggerUtil {
    private static Logger logger;

    static {
        logger = Logger.getLogger(LoggerUtil.class.getName());
        logger.setUseParentHandlers(false); // Prevent duplicate logs in console

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        consoleHandler.setFormatter(new SimpleFormatter());
        logger.addHandler(consoleHandler);

        try {
            FileHandler fileHandler = new FileHandler("logs/test.log", true);
            fileHandler.setLevel(Level.ALL);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
        } catch (IOException e) {
            logger.warning("Failed to create log file handler: " + e.getMessage());
        }

        logger.setLevel(Level.ALL);
    }

    private void LoggerUtil() {} // prevent instantiation

    public static void info(String message) {
        logger.info(message);
    }

    public static void warning(String message) {
        logger.warning(message);
    }

    public static void error(String message) {
        logger.severe(message);
    }

    public static void debug(String message) {
        logger.fine(message);
    }

    public static void log(Level level, String message) {
        logger.log(level, message);
    }
}
