package Algos.Lab3;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Task1 {
    // Метод: Поиск в глубину (DFS) и поиск в ширину (BFS)
    // Сложность по времени: O(h * w)
    // Сложность по памяти: O(h * w)

    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public static int dfs(char[][] grid, int sr, int sc, int h, int w, boolean[][] visited) {
        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{sr, sc});
        visited[sr][sc] = true;
        int count = 0;

        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            count++;

            for (int i = 0; i < 4; i++) {
                int nr = cur[0] + DR[i];
                int nc = cur[1] + DC[i];

                if (nr >= 0 && nr < h && nc >= 0 && nc < w && grid[nr][nc] == '.' && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    stack.push(new int[]{nr, nc});
                }
            }
        }
        return count;
    }

    public static int bfs(char[][] grid, int sr, int sc, int h, int w, boolean[][] visited) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{sr, sc});
        visited[sr][sc] = true;
        int count = 0;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            count++;

            for (int i = 0; i < 4; i++) {
                int nr = cur[0] + DR[i];
                int nc = cur[1] + DC[i];

                if (nr >= 0 && nr < h && nc >= 0 && nc < w && grid[nr][nc] == '.' && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.add(new int[]{nr, nc});
                }
            }
        }
        return count;
    }

    public static void solve(int h, int w, char[][] grid, int sr, int sc, int tr, int tc) {
        if (grid[sr][sc] == '#' || grid[tr][tc] == '#') {
            System.out.println("NO 0 0");
            return;
        }

        boolean[][] visitedDFS = new boolean[h][w];
        int countStack = dfs(grid, sr, sc, h, w, visitedDFS);

        boolean[][] visitedBFS = new boolean[h][w];
        int countQueue = bfs(grid, sr, sc, h, w, visitedBFS);

        if (visitedDFS[tr][tc]) {
            System.out.println("YES " + countStack + " " + countQueue);
        } else {
            System.out.println("NO 0 0");
        }
    }

    public static void main(String[] args) {
        String testInput = """
                4 5
                ..#..
                ..#..
                ....#
                ...#.
                0 0 3 2
                """;

        Scanner scanner = new Scanner(System.in);

        // Scanner scanner = new Scanner(testInput);

        if (scanner.hasNextInt()) {
            int h = scanner.nextInt();
            int w = scanner.nextInt();

            char[][] grid = new char[h][w];
            for (int i = 0; i < h; i++) {
                grid[i] = scanner.next().toCharArray();
            }

            int sr = scanner.nextInt();
            int sc = scanner.nextInt();
            int tr = scanner.nextInt();
            int tc = scanner.nextInt();

            solve(h, w, grid, sr, sc, tr, tc);
        }
    }
}
