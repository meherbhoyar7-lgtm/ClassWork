import java.util.*;

public class MagicSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                mat[i][j] = sc.nextInt();

        int sumDiag1 = 0, sumDiag2 = 0;
        for (int i = 0; i < n; i++) {
            sumDiag1 += mat[i][i];
            sumDiag2 += mat[i][n - 1 - i];
        }

        boolean magic = sumDiag1 == sumDiag2;
        for (int i = 0; i < n && magic; i++) {
            int rowSum = 0, colSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += mat[i][j];
                colSum += mat[j][i];
            }
            if (rowSum != sumDiag1 || colSum != sumDiag1) magic = false;
        }

        System.out.println(magic ? "Magic Square" : "Not a Magic Square");
    }
}
