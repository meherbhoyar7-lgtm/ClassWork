import java.util.Scanner;

public class NaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = scanner.nextInt();

        int i = 1;
        long sum = 0;

        System.out.print("First " + n + " natural numbers: ");
        while (i <= n) {
            System.out.print(i + " ");
            sum += i;
            i++;
        }

        System.out.println("\nSum: " + sum);
        scanner.close();
    }
}
