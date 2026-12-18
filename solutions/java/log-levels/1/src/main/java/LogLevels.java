public class LogLevels {
    
    public static String message(String logLine) {
        String [] splitMessage = logLine.split(":");
        return splitMessage[1].strip();
    }

    public static String logLevel(String logLine) {
        String [] splitMessage = logLine.replace("[","").replace("]","").split(":");
        return splitMessage[0].toLowerCase();
    }

    public static String reformat(String logLine) {
        return LogLevels.message(logLine) + " (" + LogLevels.logLevel(logLine) + ")";
    }
}
