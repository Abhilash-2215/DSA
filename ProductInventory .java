import java.util.HashMap;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int stock;

    Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

public class ProductInventory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Product> inventory = new HashMap<>();

        while (true) {
            System.out.println("\n1.Add Product");
            System.out.println("2.Update Stock");
            System.out.println("3.Search Product");
            System.out.println("4.Display Low Stock Products");
            System.out.println("5.Total Inventory Value");
            System.out.println("6.Display All Products");
            System.out.println("7.Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock: ");
                    int stock = sc.nextInt();

                    inventory.put(id, new Product(name, price, stock));
                    System.out.println("Product Added");
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    if (inventory.containsKey(id)) {
                        System.out.print("Enter New Stock: ");
                        inventory.get(id).stock = sc.nextInt();
                        System.out.println("Stock Updated");
                    } else {
                        System.out.println("Product Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    if (inventory.containsKey(id)) {
                        Product p = inventory.get(id);
                        System.out.println("Name: " + p.name);
                        System.out.println("Price: " + p.price);
                        System.out.println("Stock: " + p.stock);
                    } else {
                        System.out.println("Product Not Found");
                    }
                    break;

                case 4:
                    System.out.println("Products with Stock Below 10:");
                    for (Integer key : inventory.keySet()) {
                        Product p = inventory.get(key);
                        if (p.stock < 10) {
                            System.out.println(key + " " + p.name + " Stock: " + p.stock);
                        }
                    }
                    break;

                case 5:
                    double total = 0;
                    for (Product p : inventory.values()) {
                        total += p.price * p.stock;
                    }
                    System.out.println("Total Inventory Value: " + total);
                    break;

                case 6:
                    for (Integer key : inventory.keySet()) {
                        Product p = inventory.get(key);
                        System.out.println(
                                key + " " + p.name + " Price: " + p.price + " Stock: " + p.stock);
                    }
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}