package module14;

import java.util.*;

public class ShortestPathBFS {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    ShortestPathBFS(int v) {
        vertices = v;
        adjList = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add edge (undirected graph)
    void addEdge(int src, int dest) {
        adjList[src].add(dest);
        adjList[dest].add(src);
    }

    // BFS to find shortest path
    void shortestPath(int start) {

        boolean[] visited = new boolean[vertices];
        int[] distance = new int[vertices];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        distance[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adjList[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[node] + 1;
                    queue.add(neighbor);
                }
            }
        }

        // Print distances
        System.out.println("Shortest distances from node " + start + ":");
        for (int i = 0; i < vertices; i++) {
            System.out.println("To " + i + " → " + distance[i]);
        }
    }

    public static void main(String[] args) {

        ShortestPathBFS graph = new ShortestPathBFS(6);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);

        graph.shortestPath(0);
    }
}