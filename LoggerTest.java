
abstract class AbstractLogger {
    static int INFO = 1;
    static int DEBUG = 2;
    static int ERROR = 3;
    int logleval;

    public AbstractLogger(int logleval) {
        this.logleval = logleval;
    }

    AbstractLogger nextLogProcessor;

    public void setNextLogProcessor(AbstractLogger nextLogProcessor) {
        this.nextLogProcessor = nextLogProcessor;
    }

    public void log(int logleval, String message) {
        if (this.logleval == logleval) {
            write(message);
        }
        if (nextLogProcessor != null) {
            nextLogProcessor.log(logleval, message);
        }
    }

    abstract void write(String message);
}

class ConsoleLogger extends AbstractLogger {
    int level;

    public ConsoleLogger(int level) {
        super(level);
        this.level = level;
    }

    @Override
    protected void write(String message) {
        System.out.println("Standard Console::Logger: " + message);
    }
}

class ErrorLogger extends AbstractLogger {
    int level;

    public ErrorLogger(int level) {
        super(level);
        this.level = level;
    }

    @Override
    protected void write(String message) {
        System.out.println("Error Console::Logger: " + message);
    }
}

class FileLogger extends AbstractLogger {
    int level;

    public FileLogger(int level) {
        super(level);
        this.level = level;
    }

    @Override
    protected void write(String message) {
        System.out.println("File::Logger: " + message);
    }
}


public class LoggerTest {
    private static AbstractLogger getChainOfLoggers() {

        AbstractLogger errorLogger = new ErrorLogger(AbstractLogger.ERROR);
        AbstractLogger fileLogger = new FileLogger(AbstractLogger.DEBUG);
        AbstractLogger consoleLogger = new ConsoleLogger(AbstractLogger.INFO);

        errorLogger.setNextLogProcessor(fileLogger);
        fileLogger.setNextLogProcessor(consoleLogger);

        return errorLogger;
    }

    public static void main(String[] args) {
        AbstractLogger loggerChain = getChainOfLoggers();

        loggerChain.log(AbstractLogger.INFO,
                "This is an information.");

        loggerChain.log(AbstractLogger.DEBUG,
                "This is an debug level information.");

        loggerChain.log(AbstractLogger.ERROR,
                "This is an error information.");
    }
}
