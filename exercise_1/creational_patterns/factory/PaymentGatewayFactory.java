package exercise_1.creational_patterns.factory;

// --- Factory: PaymentGatewayFactory.java ---
public class PaymentGatewayFactory {
    public static PaymentGateway createPaymentGateway(String type) {
        if ("CreditCard".equalsIgnoreCase(type)) {
            return new CreditCardGateway();
        } else if ("PayPal".equalsIgnoreCase(type)) {
            return new PayPalGateway();
        }
        return null;
    }
}