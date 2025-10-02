package exercise_1.behavioural_patterns.observer;
import java.util.ArrayList;
import java.util.List;

// --- Concrete Subject: OnlineProduct.java ---
public class OnlineProduct implements Product {
    private List<Customer> observers = new ArrayList<>();
    private String productName;
    private boolean inStock = false;

    public OnlineProduct(String productName) {
        this.productName = productName;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
        if (this.inStock) {
            System.out.println("\n'" + productName + "' is now in stock. Notifying customers...");
            notifyObservers();
        }
    }

    @Override
    public void addObserver(Customer customer) {
        observers.add(customer);
    }

    @Override
    public void removeObserver(Customer customer) {
        observers.remove(customer);
    }

    @Override
    public void notifyObservers() {
        for (Customer observer : observers) {
            observer.update(productName);
        }
    }
}