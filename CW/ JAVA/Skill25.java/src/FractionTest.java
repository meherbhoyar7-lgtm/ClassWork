import java.util.*;

class Fraction {
    int num, den;

    Fraction(int num, int den) {
        this.num = num;
        this.den = den;
        simplify();
    }

    void simplify() {
        int gcd = gcd(num, den);
        num /= gcd;
        den /= gcd;
    }

    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    Fraction add(Fraction f) {
        int n = num * f.den + f.num * den;
        int d = den * f.den;
        return new Fraction(n, d);
    }

    public String toString() {
        return num + "/" + den;
    }
}

public class FractionTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first fraction (num den): ");
        Fraction f1 = new Fraction(sc.nextInt(), sc.nextInt());
        System.out.print("Enter second fraction (num den): ");
        Fraction f2 = new Fraction(sc.nextInt(), sc.nextInt());

        Fraction sum = f1.add(f2);
        System.out.println("Sum = " + sum);
    }
}
