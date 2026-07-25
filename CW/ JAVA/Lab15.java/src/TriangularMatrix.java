public class TriangularMatrix
   {
    public static void printUpperLower(int[][] mat) {
        int n = mat.length;
        System.out.println("Upper triangular elements:");
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {  // i <= j
                System.out.print(mat[i][j] + " ");
            }
        }
        System.out.println("\nLower triangular elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {  // i >= j
                System.out.print(mat[i][j] + " ");
            }
        }
        System.out.println();
    }
}
