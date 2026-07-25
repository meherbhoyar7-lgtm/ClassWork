import java.util.*;

// Generic Product Class
class Product<T> {
    T id;
    String name;
    double price;

    Product(T id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return id + "  " + name + "  ₹" + price;
    }
}

// Generic Billing Class
class Bill<T> {
    ArrayList<Product<T>> items = new ArrayList<>();

    void addItem(Product<T> p) {
        items.add(p);
    }

    double getTotal() {
        double sum = 0;
        for (Product<T> p : items) sum += p.price;
        return sum;
    }

    void showBill() {
        System.out.println("\n--- BILL DETAILS ---");
        for (Product<T> p : items)
            System.out.println(p);
        System.out.println("Total Amount: ₹" + getTotal());
    }
}

public class ProductBilling {
    public static void main(String[] args) {

        Bill<Integer> bill = new Bill<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Product  2.View Bill  3.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    bill.addItem(new Product<>(id, name, price));
                    System.out.println("Added!");
                    break;

                case 2:
                    bill.showBill();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
