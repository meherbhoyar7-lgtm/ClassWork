import java.util.Scanner;

public class ReverseNumber
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int number;
        do {
            System.out.print("Enter a three-digit number (100-999): ");
            number = scanner.nextInt();
        } while (number < 100 || number > 999);

        int original = number;
        int reversed = 0;

        System.out.println("Original: " + original);
        System.out.print("Reversed: ");

        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            System.out.print(digit);
            number /= 10;
        }

        System.out.println("\nReversed number: " + reversed);
        scanner.close();
    }
}
