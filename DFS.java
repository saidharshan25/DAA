import java.util.Scanner;
public class DFS {
    static void dfs(int[][] graph, boolean[] visited, int vertex, int n) {
        visited[vertex] = true;
        System.out.print(vertex + " ");
        for (int i = 0; i < n; i++) {
            if (graph[vertex][i] == 1 && !visited[i]) {
                dfs(graph, visited, i, n);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();
        int[][] graph = new int[n][n];
        System.out.println("Enter adjacency matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }
        boolean[] visited = new boolean[n];
        System.out.print("Enter starting vertex: ");
        int start = sc.nextInt();
        System.out.print("DFS Traversal: ");
        dfs(graph, visited, start, n);
        sc.close();
    }
}
