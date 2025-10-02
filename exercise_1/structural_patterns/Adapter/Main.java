package exercise_1.structural_patterns.Adapter;

// Logging Service Integration
// Use Case: Your application has its own logging interface that is used everywhere. You decide to integrate a powerful, third-party logging library, but its method names are different. Instead of changing every logging call in your application, you create an adapter that wraps the third-party library and makes it compatible with your application's interface.

// --- Main.java ---
public class Main {
    public static void main(String[] args) {
        // Our application code only knows about ILogger
        // We can easily swap out the implementation
        SuperLogger externalLogger = new SuperLogger();
        ILogger logger = new SuperLoggerAdapter(externalLogger);

        logger.logInfo("User logged in successfully.");
        logger.logError("Failed to connect to database.");
    }
}
