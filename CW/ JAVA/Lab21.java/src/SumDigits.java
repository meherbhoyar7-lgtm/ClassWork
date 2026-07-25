public class SumDigits {
    public static int sumDigits(int n) {
        if (n == 0) return 0;
        return (n % 10) + sumDigits(n / 10);
    }

    public static void main(String[] args) {
        int num = 123;
        System.out.println("Sum of digits of " + num + " is " + sumDigits(num));  // Output: 6
    }
}
