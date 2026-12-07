package Algos.Lab3;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Task4 {
    // Метод: Алгоритм Кана с PriorityQueue (детерминированная топологическая сортировка и поиск цикла)
    // Сложность по времени: O((n + m) * log n)
    // Сложность по памяти: O(n + m)

    public static void solve(int n, List<Integer>[] adj, int[] inDegree) {
        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                ready.add(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!ready.isEmpty()) {
            int u = ready.poll();
            order.add(u);

            for (int v : adj[u]) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    ready.add(v);
                }
            }
        }

        if (order.size() == n) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < order.size(); i++) {
                if (i > 0) sb.append(" ");
                sb.append(order.get(i));
            }
            System.out.println(sb);
        } else {
            System.out.println("CYCLE");
        }
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        String testInput = """
                4 3 3 0
                0 1
                1 2
                2 3
                """;

        String testInputNoCycle = """
                4 3 2 3
                0 2
                0 3
                1 3
                """;

        Scanner scanner = new Scanner(System.in);

        // Scanner scanner = new Scanner(testInput);
        // Scanner scanner = new Scanner(testInputNoCycle);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            int u = scanner.nextInt();
            int v = scanner.nextInt();

            List<Integer>[] adj = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                adj[i] = new ArrayList<>();
            }
            int[] inDegree = new int[n];

            for (int i = 0; i < m; i++) {
                int from = scanner.nextInt();
                int to = scanner.nextInt();
                adj[from].add(to);
                inDegree[to]++;
            }

            if (scanner.hasNextInt()) {
                u = scanner.nextInt();
                if (scanner.hasNextInt()) {
                    v = scanner.nextInt();
                }
            }

            adj[u].add(v);
            inDegree[v]++;

            solve(n, adj, inDegree);
        }
    }
}
