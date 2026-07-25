import java.util.*;

class Item {
    String name;
    double price;
    int quantity;

    Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double totalValue() {
        return price * quantity;
    }

    void display() {
        System.out.println(name + " | Price: " + price + " | Qty: " + quantity + " | Total: " + totalValue());
    }
}

public class InventoryTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        sc.nextLine();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt(); sc.nextLine();

            items[i] = new Item(name, price, qty);
        }

        System.out.println("\nInventory:");
        for (Item item : items) item.display();
    }
}
