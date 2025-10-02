package exercise_1.creational_patterns.builder;

// --- Product: DatabaseConfig.java ---
public class DatabaseConfig {
    // Required
    private final String hostname;
    // Optional
    private final int port;
    private final String username;
    private final String password;
    private final int timeout;

    private DatabaseConfig(Builder builder) {
        this.hostname = builder.hostname;
        this.port = builder.port;
        this.username = builder.username;
        this.password = builder.password;
        this.timeout = builder.timeout;
    }

    @Override
    public String toString() {
        return "DatabaseConfig [hostname=" + hostname + ", port=" + port + ", username=" + username + ", timeout=" + timeout + "]";
    }

    // --- Static Inner Builder Class ---
    public static class Builder {
        // Required
        private final String hostname;
        // Optional with default values
        private int port = 3306;
        private String username = "root";
        private String password = "";
        private int timeout = 5000;

        public Builder(String hostname) {
            this.hostname = hostname;
        }

        public Builder withPort(int port) {
            this.port = port;
            return this;
        }

        public Builder withCredentials(String username, String password) {
            this.username = username;
            this.password = password;
            return this;
        }

        public Builder withTimeout(int timeout) {
            this.timeout = timeout;
            return this;
        }

        public DatabaseConfig build() {
            return new DatabaseConfig(this);
        }
    }
}

