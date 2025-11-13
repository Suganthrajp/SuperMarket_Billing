package supermarket.billing;
import java.util.HashMap;
import java.util.Scanner;
public class SupermarketBillingSystem {
// Product class to store product details
static class Product {
private String id;
private String name;
private int quantity;
private double price;
public Product(String id, String name, int quantity, double price) {
this.id = id;
this.name = name;
this.quantity = quantity;
this.price = price;
}
public String getId() {
return id;
}
public String getName() {
return name;
}
public int getQuantity() {
return quantity;
}
public void setQuantity(int quantity) {
this.quantity = quantity;
}
public double getPrice() {
return price;
}

12
public double getTotalValue() {
return quantity * price;
}
@Override
public String toString() {
return "ID: " + id + ", Name: " + name + ", Quantity: " + quantity + ", Price: $"
+ price + ", Total Value: $" + getTotalValue();
}
}
// Inventory class to manage stock and transactions
static class Inventory {
private HashMap<String, Product> stock;
public Inventory() {
stock = new HashMap<>();
}
// Add or update a product in the inventory
public void addProduct(String id, String name, int quantity, double price) {
if (stock.containsKey(id)) {
Product product = stock.get(id);
product.setQuantity(product.getQuantity() + quantity);
System.out.println("Product updated successfully.");
} else {
stock.put(id, new Product(id, name, quantity, price));
System.out.println("Product added successfully.");
}
}
// Sell a product and update stock
public void sellProduct(String id, int quantity) {
if (stock.containsKey(id)) {
Product product = stock.get(id);
if (product.getQuantity() >= quantity) {
product.setQuantity(product.getQuantity() - quantity);
System.out.println(quantity + " units of " + product.getName() + " sold
successfully.");
} else {
System.out.println("Insufficient stock for " + product.getName() + ".");
}
} else {
System.out.println("Product not found.");

13

}
}
// Display the current stock
public void displayStock() {
if (stock.isEmpty()) {
System.out.println("No products in stock.");
} else {
System.out.println("\n--- Current Stock ---");
for (Product product : stock.values()) {
System.out.println(product);
}
}
}
// Generate a detailed report of all products and inventory value
public void generateReport() {
double totalInventoryValue = 0;
System.out.println("\n--- Inventory Report ---");
for (Product product : stock.values()) {
System.out.println(product);
totalInventoryValue += product.getTotalValue();
}
System.out.println("Total Inventory Value: $" + totalInventoryValue);
}
}
public static void main(String[] args) {
Inventory inventory = new Inventory();
Scanner scanner = new Scanner(System.in);
System.out.println("Welcome to the Supermarket Billing System!");
while (true) {
System.out.println("\n--- Menu ---");
System.out.println("1. Add Product");
System.out.println("2. Sell Product");
System.out.println("3. Display Stock");
System.out.println("4. Generate Report");
System.out.println("5. Exit");
System.out.print("Enter your choice: ");
int choice = scanner.nextInt();
scanner.nextLine(); // Consume newline character

14

switch (choice) {
case 1:
System.out.print("Enter product ID: ");
String id = scanner.nextLine();
System.out.print("Enter product name: ");
String name = scanner.nextLine();
System.out.print("Enter quantity: ");
int quantity = scanner.nextInt();
System.out.print("Enter price: ");
double price = scanner.nextDouble();
inventory.addProduct(id, name, quantity, price);
break;
case 2:
System.out.print("Enter product ID: ");
id = scanner.nextLine();
System.out.print("Enter quantity to sell: ");
quantity = scanner.nextInt();
inventory.sellProduct(id, quantity);
break;
case 3:
inventory.displayStock();
break;
case 4:
inventory.generateReport();
break;
case 5:
System.out.println("Thank you for using the Supermarket Billing System.
Goodbye!");
scanner.close();
System.exit(0);
default:
System.out.println("Invalid choice. Please try again.");
}
}
}
}
