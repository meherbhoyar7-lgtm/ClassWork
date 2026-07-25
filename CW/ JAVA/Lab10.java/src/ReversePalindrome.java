import java.util.Scanner;

public class ReversePalindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int original = number;

        // Reverse using nested loops
        int reversed = 0;
        int temp = number;
        while (temp > 0) {
            int digitCount = 0;
            int innerTemp = temp;
            // Count digits in current number
            while (innerTemp > 0) {
                innerTemp /= 10;
                digitCount++;
            }
            // Extract last digit and build reverse
            int digit = temp % 10;
            reversed += digit * Math.pow(10, digitCount - 1);
            temp /= 10;
        }

        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
        System.out.println("Is Palindrome: " + (original == reversed));

        scanner.close();
    }
}
