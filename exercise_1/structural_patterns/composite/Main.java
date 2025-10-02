package exercise_1.structural_patterns.composite;

/*Furniture Pricing
Use Case: In a furniture store's inventory system, 
you have individual items (a chair, a table) and 
composite items (a dining set containing one table and four chairs). 
The Composite pattern allows you to treat both individual products 
and bundles of products uniformly. You can call getPrice() on a single chair or 
on an entire dining set, and it will work seamlessly.
*/

// ---Main.java ---
public class Main {
    public static void main(String[] args) {
        Product table = new IndividualProduct("Dining Table", 10000);
        Product chair = new IndividualProduct("Chair", 2500);
        Product coffeeTable = new IndividualProduct("Coffee Table", 4000);

        // Create a composite bundle
        ProductBundle diningSet = new ProductBundle("Dining Set");
        diningSet.addProduct(table);
        diningSet.addProduct(chair);
        diningSet.addProduct(chair);
        diningSet.addProduct(chair);
        diningSet.addProduct(chair);

        // Create the top-level collection for all furniture
        ProductBundle homeFurniture = new ProductBundle("My Home Furniture");
        homeFurniture.addProduct(coffeeTable);
        homeFurniture.addProduct(diningSet);

        // Display prices
        homeFurniture.showPrice();
    }
}