import java.util.*;

class Item implements Comparable<Item> {
    int id;
    String name;

    Item(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Sort by ID
    public int compareTo(Item other) {
        return this.id - other.id;
    }

    public String toString() {
        return id + " - " + name;
    }
}

public class InventoryTreeSet {
    public static void main(String[] args) {

        TreeSet<Item> stock = new TreeSet<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.Remove  3.Display  4.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Item ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Item Name: ");
                    String name = sc.nextLine();

                    stock.add(new Item(id, name));
                    System.out.println("Item Added!");
                    break;

                case 2:
                    System.out.print("Enter Item ID to Remove: ");
                    int rid = sc.nextInt();
                    stock.removeIf(i -> i.id == rid);
                    System.out.println("Removed (if existed).");
                    break;

                case 3:
                    System.out.println("\n--- Inventory Items (Sorted) ---");
                    for (Item i : stock) System.out.println(i);
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
