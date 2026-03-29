package module14;

import java.util.*;

public class GraphNeighbors {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    GraphNeighbors(int v) {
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

    // Print neighbors of a node
    void printNeighbors(int node) {
        if (node < 0 || node >= vertices) {
            System.out.println("Invalid node");
            return;
        }

        System.out.print("Neighbors of node " + node + ": ");

        for (int neighbor : adjList[node]) {
            System.out.print(neighbor + " ");
        }
    }

    public static void main(String[] args) {

        GraphNeighbors graph = new GraphNeighbors(5);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);

        int node = 1;
        graph.printNeighbors(node);
    }
}