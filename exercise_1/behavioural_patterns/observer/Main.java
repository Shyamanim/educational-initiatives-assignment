package exercise_1.behavioural_patterns.observer;

// E-commerce Stock Notification
// Use Case: On an e-commerce site, customers want to be notified when an out-of-stock product becomes available again. The Observer pattern is perfect for this. The product is the "subject," and customers are the "observers." When the product's availability changes, it automatically notifies all subscribed customers.

// ---Main.java ---
public class Main {
    public static void main(String[] args) {
        // The product (subject)
        OnlineProduct phone = new OnlineProduct("SuperPhone X");

        // The customers (observers)
        Customer alice = new EmailNotifier("alice@example.com");
        Customer bob = new EmailNotifier("bob@example.com");

        // Customers subscribe to the product
        phone.addObserver(alice);
        phone.addObserver(bob);

        System.out.println("Initially, the product is out of stock.");

        // The product comes back in stock, which triggers notifications
        phone.setInStock(true);
    }
}