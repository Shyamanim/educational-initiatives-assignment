package exercise_1.structural_patterns.composite;
import java.util.ArrayList;
import java.util.List;

// --- Composite: ProductBundle.java ---
public class ProductBundle implements Product {
    private String name;
    private List<Product> products = new ArrayList<>();

    public ProductBundle(String name) {
        this.name = name;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    @Override
    public int getPrice() {
        int totalPrice = 0;
        for (Product product : products) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }

    @Override
    public void showPrice() {
        System.out.println(name + " (Total: $" + getPrice() + ")");
        for (Product product : products) {
            System.out.print("  - ");
            product.showPrice();
        }
    }
}
