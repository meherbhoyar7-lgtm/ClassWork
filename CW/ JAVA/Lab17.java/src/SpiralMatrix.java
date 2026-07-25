import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static List<Integer> spiralOrder(int[][] mat) {
        List<Integer> result = new ArrayList<>();
        if (mat.length == 0) return result;
        int top = 0, bottom = mat.length - 1, left = 0, right = mat[0].length - 1;
        while (top <= bottom && left <= right) {
            // Top row
            for (int j = left; j <= right; j++) result.add(mat[top][j]);
            top++;
            // Right column
            for (int i = top; i <= bottom; i++) result.add(mat[i][right]);
            right--;
            // Bottom row (if valid)
            if (top <= bottom) {
                for (int j = right; j >= left; j--) result.add(mat[bottom][j]);
                bottom--;
            }
            // Left column (if valid)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) result.add(mat[i][left]);
                left++;
            }
        }
        return result;
    }
}
