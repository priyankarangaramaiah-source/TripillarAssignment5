package module14;

import java.util.*;

public class GraphCycleDetection {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    GraphCycleDetection(int v) {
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

    // DFS to detect cycle
    boolean dfs(int node, boolean[] visited, int parent) {
        visited[node] = true;

        for (int neighbor : adjList[node]) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, visited, node))
                    return true;
            }
            else if (neighbor != parent) {
                return true; // cycle found
            }
        }
        return false;
    }

    // Check cycle
    boolean hasCycle() {
        boolean[] visited = new boolean[vertices];

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (dfs(i, visited, -1))
                    return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        GraphCycleDetection graph = new GraphCycleDetection(5);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 1); // creates cycle

        if (graph.hasCycle())
            System.out.println("Graph contains a cycle");
        else
            System.out.println("No cycle found");
    }
}