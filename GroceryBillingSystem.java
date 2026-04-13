import java.util.Scanner;

class Item {
    private String name;
    private double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return price * quantity; }
}

class Bill {
    private Item[] items;
    private double total;
    private double tax;
    private double grandTotal;

    public Bill(Item[] items) {
        this.items = items;
        calculateTotals();
    }

    private void calculateTotals() {
        total = 0;
        for (Item item : items) {
            total += item.getTotal();
        }
        tax = total * 0.05; // 5% GST
        grandTotal = total + tax;
    }

    public void generateReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("------ Grocery Bill ------\n");
        receipt.append("Item\tPrice\tQty\tTotal\n");

        for (Item item : items) {
            receipt.append(item.getName()).append("\t")
                   .append(item.getPrice()).append("\t")
                   .append(item.getQuantity()).append("\t")
                   .append(item.getTotal()).append("\n");
        }

        receipt.append("\nTotal: ").append(total).append("\n");
        receipt.append("Tax (5%): ").append(tax).append("\n");
        receipt.append("Grand Total: ").append(grandTotal).append("\n");

        System.out.println(receipt.toString());
    }
}

public class GroceryBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Item " + (i+1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            sc.nextLine(); // consume newline

            items[i] = new Item(name, price, qty);
        }

        Bill bill = new Bill(items);
        bill.generateReceipt();

        sc.close();
    }
}

