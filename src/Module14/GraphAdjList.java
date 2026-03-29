package module14;

import java.util.*;

public class GraphAdjList {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    GraphAdjList(int v) {
        vertices = v;
        adjList = new LinkedList[v];

        for (int i = 0; i < v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add edge
    void addEdge(int src, int dest) {
        adjList[src].add(dest);   // directed graph

        // Uncomment below line for undirected graph
        // adjList[dest].add(src);
    }

    // Print graph
    void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + " -> ");
            for (int neighbor : adjList[i]) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        GraphAdjList graph = new GraphAdjList(5);

        // Adding edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        System.out.println("Adjacency List Representation:");
        graph.printGraph();
    }
}