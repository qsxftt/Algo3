package Algos.Lab3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Task4 {
    // Метод: Топологическая сортировка и поиск цикла
    // Сложность по времени: O(n + m) - обход всех вершин и дуг через очереди входящих степеней
    // Сложность по памяти: O(n + m) - хранение графа и массива входящих степеней

    public static void solve(int n, List<Integer>[] adj, int[] inDegree) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);

            for (int v : adj[u]) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.add(v);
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
        Scanner scanner = new Scanner(System.in);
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
