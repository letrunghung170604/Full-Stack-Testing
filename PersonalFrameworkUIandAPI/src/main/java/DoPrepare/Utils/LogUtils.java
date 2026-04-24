package DoPrepare.Utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogUtils {

    private LogUtils() {
    }

    private static Logger getLogger() {
        Class<?> callerClass = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
                .walk(frames -> frames
                        .skip(2)
                        .findFirst()
                        .<Class<?>>map(StackWalker.StackFrame::getDeclaringClass)
                        .orElse(LogUtils.class));

        return LogManager.getLogger(callerClass);
    }

    // INFO
    public static void info(String message) {
        getLogger().info(message);
    }

    public static void info(Object object) {
        getLogger().info(object);
    }

    // WARN
    public static void warn(String message) {
        getLogger().warn(message);
    }

    public static void warn(Object object) {
        getLogger().warn(object);
    }

    // ERROR
    public static void error(String message) {
        getLogger().error(message);
    }

    public static void error(Object object) {
        getLogger().error(object);
    }

    public static void error(Throwable throwable) {
        getLogger().error(throwable);
    }

    // FATAL
    public static void fatal(String message) {
        getLogger().fatal(message);
    }

    public static void fatal(Object object) {
        getLogger().fatal(object);
    }

    // DEBUG
    public static void debug(String message) {
        getLogger().debug(message);
    }

    public static void debug(Object object) {
        getLogger().debug(object);
    }
}