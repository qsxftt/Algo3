package Algos.Lab3;

import java.util.Arrays;
import java.util.Scanner;

public class Task3 {
    // Метод: Алгоритм Краскала
    // Сложность по времени: O(m * log m) - сортировка рёбер по весу
    // Сложность по памяти: O(n + m) - хранение рёбер и массива DSU

    private static int find(int[] parent, int i) {
        if (parent[i] == i) {
            return i;
        }
        parent[i] = find(parent, parent[i]);
        return parent[i];
    }

    private static boolean union(int[] parent, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA != rootB) {
            parent[rootA] = rootB;
            return true;
        }
        return false;
    }

    public static void solve(int n, int m, int[][] edges) {
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int totalCost = 0;
        int edgeCount = 0;

        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            if (u == v) {
                continue;
            }

            if (union(parent, u, v)) {
                totalCost += w;
                edgeCount++;
            }
        }

        System.out.println("cost=" + totalCost + " edges=" + edgeCount);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();

            int[][] edges = new int[m][3];
            for (int i = 0; i < m; i++) {
                edges[i][0] = scanner.nextInt(); // u
                edges[i][1] = scanner.nextInt(); // v
                edges[i][2] = scanner.nextInt(); // w
            }

            solve(n, m, edges);
        }
    }
}
