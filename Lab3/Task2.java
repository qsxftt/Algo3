package Algos.Lab3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Task2 {
    // Метод: Алгоритм Дейкстры
    // Сложность по времени: O(n^2) - простой поиск минимума по массиву
    // Сложность по памяти: O(n^2) - матрица смежности и массивы расстояний

    public static void solve(int n, int m, int s, int t, int[][] cost) {
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[s] = 0;

        for (int step = 0; step < n; step++) {
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }

            if (u == -1 || dist[u] == Integer.MAX_VALUE) {
                break;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (cost[u][v] != -1) {
                    int w = cost[u][v];
                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        parent[v] = u;
                    }
                }
            }
        }

        if (dist[t] == Integer.MAX_VALUE) {
            System.out.println("NO PATH");
            return;
        }

        List<Integer> path = new ArrayList<>();
        for (int cur = t; cur != -1; cur = parent[cur]) {
            path.add(cur);
        }
        Collections.reverse(path);

        StringBuilder sb = new StringBuilder();
        sb.append("distance=").append(dist[t]).append(" path=");
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(path.get(i));
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            int s = scanner.nextInt();
            int t = scanner.nextInt();

            int[][] cost = new int[n][n];
            for (int i = 0; i < n; i++) {
                Arrays.fill(cost[i], -1);
            }

            for (int i = 0; i < m; i++) {
                int u = scanner.nextInt();
                int v = scanner.nextInt();
                int w = scanner.nextInt();
                if (cost[u][v] == -1 || w < cost[u][v]) {
                    cost[u][v] = w;
                }
            }

            solve(n, m, s, t, cost);
        }
    }
}
