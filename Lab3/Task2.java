package Algos.Lab3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Task2 {
    // Метод: Алгоритм Дейкстры (список смежности + приоритетная очередь)
    // Сложность по времени: O((n + m) * log n)
    // Сложность по памяти: O(n + m)

    public static void solve(int n, int s, int t, List<int[]>[] adj) {
        long[] dist = new long[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[s] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> {
            int cmp = Long.compare(a[0], b[0]);
            if (cmp != 0) return cmp;
            return Long.compare(a[1], b[1]);
        });
        pq.add(new long[]{0, s});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];

            if (d != dist[u]) {
                continue;
            }

            for (int[] edge : adj[u]) {
                int v = edge[0];
                int w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                    pq.add(new long[]{dist[v], v});
                }
            }
        }

        if (dist[t] == Long.MAX_VALUE) {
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

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        String testInput = """
                5 6 0 4
                0 1 0
                1 2 0
                0 3 2
                2 3 1
                3 4 0
                2 4 5
                """;

        // Scanner scanner = new Scanner(System.in);

        Scanner scanner = new Scanner(testInput);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            int s = scanner.nextInt();
            int t = scanner.nextInt();

            List<int[]>[] adj = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                adj[i] = new ArrayList<>();
            }

            for (int i = 0; i < m; i++) {
                int u = scanner.nextInt();
                int v = scanner.nextInt();
                int w = scanner.nextInt();
                adj[u].add(new int[]{v, w});
            }

            solve(n, s, t, adj);
        }
    }
}
