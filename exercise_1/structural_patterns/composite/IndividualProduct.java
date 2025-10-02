package exercise_1.structural_patterns.composite;

// --- Leaf: IndividualProduct.java ---
public class IndividualProduct implements Product {
    private String name;
    private int price;

    public IndividualProduct(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public void showPrice() {
        System.out.println(name + ": $" + getPrice());
    }
}
