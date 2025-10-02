package exercise_1.structural_patterns.Adapter;

// --- Adaptee (The 3rd Party Library we want to use): SuperLogger.java ---
public class SuperLogger {
    public void info(String text) {
        System.out.println("SUPERLOG [INFO]: " + text);
    }

    public void error(String text, Exception e) {
        System.out.println("SUPERLOG [ERROR]: " + text + " | Exception: " + e.getMessage());
    }
}