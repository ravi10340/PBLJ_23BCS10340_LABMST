import java.util.*;

class ProductNotFoundException extends Exception {
    ProductNotFoundException(String msg) {
        super(msg);
    }
}

public class ProductManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Double> products = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. Apply Discount");
            System.out.println("3. Display Products");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    String pid = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    products.put(pid, price);
                    System.out.println("Added product: " + pid + "=$" + price);
                    break;

                case 2:
                    System.out.print("Enter Product ID to apply discount: ");
                    String dpid = sc.nextLine();
                    System.out.print("Enter discount percentage: ");
                    double discount = sc.nextDouble();
                    sc.nextLine();

                    try {
                        if (!products.containsKey(dpid)) {
                            throw new ProductNotFoundException("Product ID not found!");
                        }
                        if (discount < 0 || discount > 100) {
                            throw new IllegalArgumentException("Discount percentage must be between 0 and 100!");
                        }
                        double oldPrice = products.get(dpid);
                        double newPrice = oldPrice - (oldPrice * discount / 100);
                        products.put(dpid, newPrice);
                        System.out.println("New price for " + dpid + ": $" + newPrice);
                    } catch (ProductNotFoundException | IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Products: " + products);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
