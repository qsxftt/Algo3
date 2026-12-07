package Algos.Lab3;

import java.util.Arrays;
import java.util.Scanner;

public class Task3 {
    // Метод: Алгоритм Краскала + DSU (сжатие путей и объединение по рангу)
    // Сложность по времени: O(m * log m) - сортировка рёбер по весу
    // Сложность по памяти: O(n + m) - хранение рёбер и массивов DSU

    private static int find(int[] parent, int i) {
        if (parent[i] == i) {
            return i;
        }
        parent[i] = find(parent, parent[i]);
        return parent[i];
    }

    private static boolean union(int[] parent, int[] rank, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA == rootB) {
            return false;
        }
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
        return true;
    }

    public static void solve(int n, int m, int[][] edges) {
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        int[] parent = new int[n];
        int[] rank = new int[n];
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

            if (union(parent, rank, u, v)) {
                totalCost += w;
                edgeCount++;
            }
        }

        System.out.println("cost=" + totalCost + " edges=" + edgeCount);
    }

    public static void main(String[] args) {
        String testInput = """
                3 4
                0 0 0
                0 1 5
                1 2 6
                0 2 20
                """;

        Scanner scanner = new Scanner(System.in);

        // Scanner scanner = new Scanner(testInput);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();

            int[][] edges = new int[m][3];
            for (int i = 0; i < m; i++) {
                edges[i][0] = scanner.nextInt();
                edges[i][1] = scanner.nextInt();
                edges[i][2] = scanner.nextInt();
            }

            solve(n, m, edges);
        }
    }
}
