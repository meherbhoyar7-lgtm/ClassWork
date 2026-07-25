import java.util.*;

public class CountSetBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int count = 0;

        while (n != 0) {
            n &= (n - 1); // remove last set bit
            count++;
        }

        System.out.println("Number of set bits = " + count);
    }
}
