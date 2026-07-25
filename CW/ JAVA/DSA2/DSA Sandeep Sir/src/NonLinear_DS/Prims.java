package NonLinear_DS;
import java.util.Scanner;

public class Prims {
    public static void main(String[] args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean[] visited = new boolean[n];
        visited[0] = true;  // Start from vertex 0
        int minCost = 0;
        int edges = 0;

        while (edges < n - 1) {
            int min = 9999;
            int u = -1, v = -1;
            // Find min edge from visited to unvisited
            for (int i = 0; i < n; i++) {
                if (visited[i]) {
                    for (int j = 0; j < n; j++) {
                        if (!visited[j] && arr[i][j] != 0 && arr[i][j] < min) {
                            min = arr[i][j];
                            u = i;
                            v = j;
                        }
                    }
                }
            }
            if (u != -1) {  // Valid edge found
                System.out.println(u + "->" + v + " (" + min + ")");
                visited[v] = true;
                minCost += min;
                edges++;
            } else {
                System.out.println("Graph not connected!");
                break;
            }
        }
        System.out.println("Minimum cost: " + minCost);
        sc.close();
    }
}
