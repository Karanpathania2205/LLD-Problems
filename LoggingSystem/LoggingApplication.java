package LoggingSystem;

import java.util.List;

public class LoggingApplication {

    public static void main(String[] args) {

        // Create output destinations
        LogAppender consoleAppender = new ConsoleAppender();
        LogAppender fileAppender = new FileAppender("app.log");

        // Initialize Logger Singleton
        Logger logger = Logger.getInstance(
                LogLevel.INFO,
                List.of(consoleAppender, fileAppender)
        );

        // Logging
        logger.log(LogLevel.DEBUG, "This is a debug message");   // ❌ Ignored
        logger.log(LogLevel.INFO, "Application started");
        logger.log(LogLevel.WARNING, "Low memory warning");
        logger.log(LogLevel.ERROR, "Null pointer exception");
        logger.log(LogLevel.FATAL, "System crash");

        // Change log level dynamically
        logger.setMinLogLevel(LogLevel.DEBUG);
        logger.log(LogLevel.DEBUG, "Debug enabled now");
    }
}

