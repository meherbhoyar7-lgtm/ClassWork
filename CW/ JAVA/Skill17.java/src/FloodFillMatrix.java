import java.util.*;

public class FloodFillMatrix {
    static void floodFill(int[][] mat, int x, int y, int prev, int newC) {
        int rows = mat.length, cols = mat[0].length;
        if (x<0 || x>=rows || y<0 || y>=cols || mat[x][y] != prev) return;

        mat[x][y] = newC;
        floodFill(mat, x+1, y, prev, newC);
        floodFill(mat, x-1, y, prev, newC);
        floodFill(mat, x, y+1, prev, newC);
        floodFill(mat, x, y-1, prev, newC);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = {
                {1,1,0,0},
                {1,0,0,1},
                {0,0,1,1},
                {0,1,1,0}
        };

        int x=1, y=1, newColor=2;
        floodFill(mat, x, y, mat[x][y], newColor);

        System.out.println("Matrix after flood fill:");
        for (int[] row : mat) System.out.println(Arrays.toString(row));
    }
}
