import java.util.*;

public class LargestSumRowCol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[r][c];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                mat[i][j] = sc.nextInt();

        int maxRowSum = Integer.MIN_VALUE, rowIdx = -1;
        for (int i = 0; i < r; i++) {
            int sum = 0;
            for (int j = 0; j < c; j++) sum += mat[i][j];
            if (sum > maxRowSum) { maxRowSum = sum; rowIdx = i; }
        }

        int maxColSum = Integer.MIN_VALUE, colIdx = -1;
        for (int j = 0; j < c; j++) {
            int sum = 0;
            for (int i = 0; i < r; i++) sum += mat[i][j];
            if (sum > maxColSum) { maxColSum = sum; colIdx = j; }
        }

        System.out.println("Largest Row Sum: " + maxRowSum + " (Row " + rowIdx + ")");
        System.out.println("Largest Column Sum: " + maxColSum + " (Column " + colIdx + ")");
    }
}
