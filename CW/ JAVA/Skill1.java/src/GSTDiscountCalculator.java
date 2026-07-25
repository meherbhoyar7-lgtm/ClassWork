import java.util.*;

public class GSTDiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost: ");
        double cost = sc.nextDouble();

        System.out.print("Enter Discount %: ");
        double discount = sc.nextDouble();

        System.out.print("Enter GST %: ");
        double gst = sc.nextDouble();

        double afterDiscount = cost - (cost * discount / 100);
        double finalPrice = afterDiscount + (afterDiscount * gst / 100);

        System.out.println("Final Price: " + finalPrice);
    }
}
