package TA3;

import java.util.*;

public class TA3 {

    private static final char[] VERTICES = {'A', 'B', 'C', 'D', 'E'};

    private static final int[][] GRAPH = {
            {0, 6, 2, 0, 0},
            {6, 0, 0, 3, 0},
            {2, 0, 0, 1, 4},
            {0, 3, 1, 0, 2},
            {0, 0, 4, 2, 0}
    };

    public static void printMatrix() {
        System.out.println("Матриця суміжності:");

        System.out.print("  ");
        for (char vertex : VERTICES) {
            System.out.print(vertex + " ");
        }
        System.out.println();

        for (int i = 0; i < GRAPH.length; i++) {
            System.out.print(VERTICES[i] + " ");

            for (int j = 0; j < GRAPH[i].length; j++) {
                System.out.print(GRAPH[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void printAdjacencyList() {
        System.out.println("\nСписок суміжності:");

        for (int i = 0; i < VERTICES.length; i++) {
            System.out.print(VERTICES[i] + ": ");

            boolean first = true;

            for (int j = 0; j < VERTICES.length; j++) {
                if (GRAPH[i][j] != 0) {
                    if (!first) {
                        System.out.print(", ");
                    }

                    System.out.print(
                            VERTICES[j] + "(" + GRAPH[i][j] + ")"
                    );

                    first = false;
                }
            }

            System.out.println();
        }
    }

    public static void bfs(int start) {
        boolean[] visited = new boolean[VERTICES.length];
        int[] distance = new int[VERTICES.length];

        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();
        List<Character> order = new ArrayList<>();

        visited[start] = true;
        distance[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            order.add(VERTICES[current]);

            for (int i = 0; i < VERTICES.length; i++) {
                if (GRAPH[current][i] != 0 && !visited[i]) {
                    visited[i] = true;
                    distance[i] = distance[current] + 1;
                    queue.add(i);
                }
            }
        }

        System.out.println("\nBFS від " + VERTICES[start] + ": " + order);

        System.out.println("Відстані BFS:");

        for (int i = 0; i < VERTICES.length; i++) {
            System.out.println(
                    VERTICES[start] + " -> " +
                            VERTICES[i] + ": " + distance[i]
            );
        }
    }

    public static void dfs(int start) {
        boolean[] visited = new boolean[VERTICES.length];

        List<Character> order = new ArrayList<>();

        dfsRecursive(start, visited, order);

        System.out.println("\nDFS від " + VERTICES[start] + ": " + order);
    }

    public static void dfsRecursive(
            int current,
            boolean[] visited,
            List<Character> order
    ) {
        visited[current] = true;
        order.add(VERTICES[current]);

        for (int i = 0; i < VERTICES.length; i++) {
            if (GRAPH[current][i] != 0 && !visited[i]) {
                dfsRecursive(i, visited, order);
            }
        }
    }

    public static void dijkstra(int start, int target) {

        int n = VERTICES.length;

        int[] distance = new int[n];
        int[] previous = new int[n];

        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(previous, -1);

        distance[start] = 0;

        for (int step = 0; step < n; step++) {

            int current = -1;

            for (int i = 0; i < n; i++) {
                if (!visited[i] &&
                        (current == -1 ||
                                distance[i] < distance[current])) {
                    current = i;
                }
            }
            if (current == -1 ||
                    distance[current] == Integer.MAX_VALUE) {
                break;
            }

            visited[current] = true;

            for (int neighbor = 0; neighbor < n; neighbor++) {

                if (GRAPH[current][neighbor] != 0 &&
                        !visited[neighbor]) {

                    int newDistance =
                            distance[current] + GRAPH[current][neighbor];

                    if (newDistance < distance[neighbor]) {
                        distance[neighbor] = newDistance;
                        previous[neighbor] = current;
                    }
                }
            }
        }

        System.out.println("\nАлгоритм Дейкстри:");

        if (distance[target] == Integer.MAX_VALUE) {
            System.out.println("Шлях не знайдено.");
            return;
        }

        List<Character> path = new ArrayList<>();

        for (int at = target; at != -1; at = previous[at]) {
            path.add(VERTICES[at]);
        }

        Collections.reverse(path);

        System.out.println("Найкоротший шлях: " + path);

        System.out.println(
                "Загальна вага шляху: " + distance[target]
        );

        System.out.println("Відстані від " + VERTICES[start] + ":");

        for (int i = 0; i < n; i++) {
            System.out.println(
                    VERTICES[i] + ": " + distance[i]
            );
        }
    }

    public static void main(String[] args) {

        int start = 0;  // A
        int target = 4; // E

        System.out.println("Практична робота №3");
        System.out.println("Алгоритми на графах");
        System.out.println("Варіант 4\n");

        printMatrix();

        printAdjacencyList();

        bfs(start);

        dfs(start);

        dijkstra(start, target);
    }
}
