package exercise_1.behavioural_patterns.observer;

// --- Subject Interface: Product.java ---
public interface Product {
    void addObserver(Customer customer);
    void removeObserver(Customer customer);
    void notifyObservers();
}