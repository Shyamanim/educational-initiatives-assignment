package exercise_1.creational_patterns.factory;

// --- Concrete Product: CreditCardGateway.java ---
public class CreditCardGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}