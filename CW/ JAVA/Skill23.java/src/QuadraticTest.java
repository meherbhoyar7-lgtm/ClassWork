import java.util.*;

class Quadratic {
    double a, b, c;

    Quadratic(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    double discriminant() {
        return b * b - 4 * a * c;
    }

    void roots() {
        double D = discriminant();
        if (D > 0) {
            double r1 = (-b + Math.sqrt(D)) / (2 * a);
            double r2 = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("Roots are real and distinct: " + r1 + ", " + r2);
        } else if (D == 0) {
            double r = -b / (2 * a);
            System.out.println("Roots are real and equal: " + r);
        } else {
            System.out.println("Roots are imaginary.");
        }
    }
}

public class QuadraticTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter coefficients a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        Quadratic eq = new Quadratic(a, b, c);
        System.out.println("Discriminant: " + eq.discriminant());
        eq.roots();
    }
}
