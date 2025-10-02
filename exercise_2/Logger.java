package exercise_2;

// --- Logger.java (Utility) ---
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void log(String level, String message) {
        System.out.println("[" + LocalDateTime.now().format(formatter) + "][" + level + "] " + message);
    }
}