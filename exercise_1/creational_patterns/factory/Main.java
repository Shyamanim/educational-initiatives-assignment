package exercise_1.creational_patterns.factory;

/*Payment Gateway
Use Case: An e-commerce application needs to process payments. 
Instead of coupling the main code to specific payment gateways like PayPal or Stripe, 
a factory is used to create the appropriate payment processor object based on user selection. 
This allows for easily adding new payment methods in the future without changing the core logic.
*/


// Main.java 
public class Main {
    public static void main(String[] args) {
        // Get a Credit Card gateway object
        PaymentGateway creditCardProcessor = PaymentGatewayFactory.createPaymentGateway("CreditCard");
        creditCardProcessor.processPayment(150.75);

        // Get a PayPal gateway object
        PaymentGateway payPalProcessor = PaymentGatewayFactory.createPaymentGateway("PayPal");
        payPalProcessor.processPayment(89.50);
    }
}