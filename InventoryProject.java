import java.io.*;
import java.util.*;

class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println(id + " | " + name + " | Qty: " + quantity + " | ₹" + price);
    }
}

class InventoryManager {
    Product[] products = new Product[100];
    int count = 0;

    void addProduct(int id, String name, int quantity, double price) {
        try {
            products[count++] = new Product(id, name, quantity, price);
            System.out.println("Product Added Successfully");
        } catch (Exception e) {
            System.out.println("Error Adding Product");
        }
    }

    void updateStock(int id, int newQty) {
        for (int i = 0; i < count; i++) {
            if (products[i].id == id) {
                products[i].quantity = newQty;
                System.out.println("Stock Updated");
                return;
            }
        }
        System.out.println("Product Not Found");
    }

    void showInventory() {
        if (count == 0) {
            System.out.println("Inventory is Empty");
            return;
        }
        System.out.println("\n--- INVENTORY LIST ---");
        for (int i = 0; i < count; i++) {
            products[i].display();
        }
    }
}

class FileManager {
    void saveToFile(InventoryManager inv) {
        try {
            FileWriter fw = new FileWriter("inventory.txt");
            for (int i = 0; i < inv.count; i++) {
                fw.write(inv.products[i].id + "," +
                         inv.products[i].name + "," +
                         inv.products[i].quantity + "," +
                         inv.products[i].price + "\n");
            }
            fw.close();
            System.out.println("Inventory Saved to File");
        } catch (Exception e) {
            System.out.println("Error Saving File");
        }
    }

    void loadFromFile(InventoryManager inv) {
        try {
            File file = new File("inventory.txt");
            if (!file.exists()) {
                System.out.println("No file found. Starting fresh.");
                return;
            }

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String data = sc.nextLine();
                String[] parts = data.split(",");
                inv.addProduct(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    Integer.parseInt(parts[2]),
                    Double.parseDouble(parts[3])
                );
            }
            sc.close();
            System.out.println("Inventory Loaded from File");

        } catch (Exception e) {
            System.out.println("Error Loading File");
        }
    }
}

public class InventoryProject {
    public static void main(String[] args) {

        InventoryManager inv = new InventoryManager();
        FileManager fm = new FileManager();
        Scanner sc = new Scanner(System.in);

        fm.loadFromFile(inv);

        while (true) {
            System.out.println("\n===== INVENTORY MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. View Inventory");
            System.out.println("4. Save to File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    inv.addProduct(id, name, qty, price);
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    inv.updateStock(pid, newQty);
                    break;

                case 3:
                    inv.showInventory();
                    break;

                case 4:
                    fm.saveToFile(inv);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}