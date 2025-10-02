package exercise_1.behavioural_patterns.observer;

// --- Concrete Observer: EmailNotifier.java ---
public class EmailNotifier implements Customer {
    private String email;

    public EmailNotifier(String email) {
        this.email = email;
    }

    @Override
    public void update(String productName) {
        System.out.println("Sending email to " + email + ": The product '" + productName + "' is now back in stock!");
    }
}

