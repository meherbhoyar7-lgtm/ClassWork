import java.util.Scanner;

public class ArithmeticCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("\n--- Arithmetic Operations ---");
        System.out.printf("Sum: %.2f + %.2f = %.2f%n", num1, num2, num1 + num2);
        System.out.printf("Difference: %.2f - %.2f = %.2f%n", num1, num2, num1 - num2);
        System.out.printf("Product: %.2f * %.2f = %.2f%n", num1, num2, num1 * num2);

        if (num2 != 0) {
            System.out.printf("Quotient: %.2f / %.2f = %.2f%n", num1, num2, num1 / num2);
            System.out.printf("Remainder: %.0f %% %.0f = %.0f%n", num1, num2, num1 % num2);
        } else {
            System.out.println("Error: Division by zero not allowed!");
        }

        scanner.close();
    }
}
