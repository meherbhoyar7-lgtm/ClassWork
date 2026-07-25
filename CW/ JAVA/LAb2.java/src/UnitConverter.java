import java.util.Scanner;

public class UnitConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Unit Converter");
        System.out.println("1. Centimeters to Meters");
        System.out.println("2. Meters to Centimeters");
        System.out.println("3. Kilograms to Grams");
        System.out.println("4. Grams to Kilograms");

        System.out.print("Choose conversion (1-4): ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        switch (choice) {
            case 1:
                System.out.printf("%.2f cm = %.2f meters%n", value, value / 100);
                break;
            case 2:
                System.out.printf("%.2f meters = %.2f cm%n", value, value * 100);
                break;
            case 3:
                System.out.printf("%.2f kg = %.2f grams%n", value, value * 1000);
                break;
            case 4:
                System.out.printf("%.2f grams = %.2f kg%n", value, value / 1000);
                break;
            default:
                System.out.println("Invalid choice!");
        }

        scanner.close();
    }
}
