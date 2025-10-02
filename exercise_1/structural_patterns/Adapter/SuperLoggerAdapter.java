package exercise_1.structural_patterns.Adapter;

// --- Adapter: SuperLoggerAdapter.java ---
public class SuperLoggerAdapter implements ILogger {
    private SuperLogger superLogger;

    public SuperLoggerAdapter(SuperLogger superLogger) {
        this.superLogger = superLogger;
    }



    @Override
    public void logInfo(String message) {
        // Adapts our logInfo call to the external library's info call
        superLogger.info(message);
    }

    @Override
    public void logError(String message) {
        // Adapts our logError call to the external library's error call
        superLogger.error(message, new RuntimeException(message));
    }
}