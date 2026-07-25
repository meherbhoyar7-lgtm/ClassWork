public class MatrixSums {
    public static int boundaryAndDiagonalSum(int[][] mat) {
        int n = mat.length, sum = 0;
        // Main diagonal
        for (int i = 0; i < n; i++) sum += mat[i][i];
        // Anti-diagonal (skip corners if already in main)
        for (int i = 0; i < n; i++) sum += mat[i][n-1-i];
        // Boundaries excluding diagonals (top, bottom, left, right)
        for (int j = 1; j < n-1; j++) {
            sum += mat[0][j] + mat[n-1][j];  // Top & bottom
            sum += mat[j][0] + mat[j][n-1];  // Left & right
        }
        return sum;
    }
}
