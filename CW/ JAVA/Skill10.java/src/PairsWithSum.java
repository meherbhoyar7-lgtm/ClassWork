import java.util.*;

public class PairsWithSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter sum K: ");
        int K = sc.nextInt();

        System.out.println("Pairs with sum " + K + ":");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == K)
                    System.out.println(arr[i] + " + " + arr[j]);
            }
        }
    }
}
