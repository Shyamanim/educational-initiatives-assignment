package exercise_1.creational_patterns.builder;

// ---Main.java ---
public class Main {
    public static void main(String[] args) {
        // Build a simple config with defaults
        DatabaseConfig basicConfig = new DatabaseConfig.Builder("localhost").build();
        System.out.println("Basic Config: " + basicConfig);

        // Build a fully custom config
        DatabaseConfig customConfig = new DatabaseConfig.Builder("prod-db.server.com")
                .withPort(5432)
                .withCredentials("admin", "secretPassword")
                .withTimeout(10000)
                .build();
        System.out.println("Custom Config: " + customConfig);
    }
}
