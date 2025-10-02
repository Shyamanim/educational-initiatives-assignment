package exercise_1.structural_patterns.Adapter;

// --- Target Interface (Our Application's Standard): ILogger.java ---
public interface ILogger {
    void logInfo(String message);
    void logError(String message);
}
