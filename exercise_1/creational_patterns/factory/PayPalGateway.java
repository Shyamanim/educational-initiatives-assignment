package exercise_1.creational_patterns.factory;

// --- Concrete Product: PayPalGateway.java ---
public class PayPalGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}