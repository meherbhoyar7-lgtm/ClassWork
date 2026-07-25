package NonLinear_DS;
import java.util.Scanner;

public class DFS {
    static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] adj = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                adj[i][j] = sc.nextInt();
            }
        }
        visited = new boolean[n];
        System.out.print("DFS: ");
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(adj, i, n);
            }
        }
        System.out.println();
        sc.close();
    }

    static void dfs(int[][] adj, int u, int n) {
        visited[u] = true;
        System.out.print(u + " ");
        for (int v = 0; v < n; v++) {
            if (adj[u][v] != 0 && !visited[v]) {
                dfs(adj, v, n);
            }
        }
    }
}
