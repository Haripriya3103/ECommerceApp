import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class EcommerceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Product list
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(1, "Phone", 20000));
        products.add(new Product(2, "Laptop", 50000));
        products.add(new Product(3, "Headphones", 2000));

        // Cart
        ArrayList<Product> cart = new ArrayList<>();

        while (true) {
            System.out.println("\n1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (Product p : products) {
                        System.out.println(p.id + " " + p.name + " ₹" + p.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    boolean found = false;

                    for (Product p : products) {
                        if (p.id == id) {
                            cart.add(p);
                            System.out.println("Added to cart!");
                            found = true;
                        }
                    }

                    if (!found) System.out.println("Product not found!");
                    break;

                case 3:
                    double total = 0;
                    for (Product p : cart) {
                        System.out.println(p.name + " ₹" + p.price);
                        total += p.price;
                    }
                    System.out.println("Total: ₹" + total);
                    break;

                case 4:
                    System.out.println("Order placed successfully!");
                    cart.clear();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}