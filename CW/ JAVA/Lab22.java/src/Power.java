public class Power {
    public static double power(double x, int n) {
        if (n == 0) return 1;
        return x * power(x, n - 1);
    }

    public static void main(String[] args) {
        double base = 2;
        int exp = 3;
        System.out.println(base + "^" + exp + " is " + power(base, exp));  // Output: 8.0
    }
}
