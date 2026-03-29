package module14;

import java.util.*;

public class DFSGraph {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    DFSGraph(int v) {
        vertices = v;
        adjList = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add edge
    void addEdge(int src, int dest) {
        adjList[src].add(dest); // directed graph

        // For undirected graph, uncomment:
        // adjList[dest].add(src);
    }

    // DFS Traversal
    void DFS(int start) {
        boolean[] visited = new boolean[vertices];
        dfsUtil(start, visited);
    }

    // Recursive helper
    void dfsUtil(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adjList[node]) {
            if (!visited[neighbor]) {
                dfsUtil(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {

        DFSGraph graph = new DFSGraph(5);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 4);

        System.out.println("DFS Traversal starting from node 0:");
        graph.DFS(0);
    }
}