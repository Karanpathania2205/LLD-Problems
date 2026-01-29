package LoggingSystem;

import java.time.LocalDateTime;
import java.util.List;

public class Logger {

    // 🔒 Singleton instance
    private static volatile Logger instance;

    // Minimum log level
    private LogLevel minLogLevel;

    // Output destinations
    private List<LogAppender> appenders;

    // 🔒 Private constructor
    private Logger(LogLevel minLogLevel, List<LogAppender> appenders) {
        this.minLogLevel = minLogLevel;
        this.appenders = appenders;
    }

    // 🔁 Double-checked locking Singleton
    public static Logger getInstance(LogLevel minLogLevel, List<LogAppender> appenders) {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger(minLogLevel, appenders);
                }
            }
        }
        return instance;
    }

    // 🧠 Core log method
    public void log(LogLevel level, String message) {

        // 🔍 Log level filtering
        if (level.ordinal() < minLogLevel.ordinal()) {
            return;
        }

        String formattedMessage = formatMessage(level, message);

        // Fan-out to all appenders
        for (LogAppender appender : appenders) {
            appender.append(formattedMessage);
        }
    }

    private String formatMessage(LogLevel level, String message) {
        return String.format(
                "%s [%s] %s",
                LocalDateTime.now(),
                level,
                message
        );
    }

    // Optional: change log level at runtime
    public void setMinLogLevel(LogLevel level) {
        this.minLogLevel = level;
    }
}

