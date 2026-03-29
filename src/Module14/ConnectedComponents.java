package module14;

import java.util.*;

public class ConnectedComponents {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    ConnectedComponents(int v) {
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

    // DFS traversal
    void dfs(int node, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : adjList[node]) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited);
            }
        }
    }

    // Count connected components
    int countComponents() {
        boolean[] visited = new boolean[vertices];
        int count = 0;

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, visited);
                count++; // new component found
            }
        }
        return count;
    }

    public static void main(String[] args) {

        ConnectedComponents graph = new ConnectedComponents(6);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(3, 4);

        // Components: {0,1,2}, {3,4}, {5}

        System.out.println("Number of connected components: " + graph.countComponents());
    }
}