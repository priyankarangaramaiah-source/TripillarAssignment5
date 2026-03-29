package module12;

import org.w3c.dom.Node;

// Node class
class Node4 {
    int data;
    Node4 left, right;

    public Node4(int value) {
        data = value;
        left = right = null;
    }
}

public class BinaryTreeCountNodes {

    Node4 root;

    // Function to count nodes
    int countNodes(Node4 node) {
        if (node == null)
            return 0;

        int leftCount = countNodes(node.left);
        int rightCount = countNodes(node.right);

        return leftCount + rightCount + 1;
    }

    public static void main(String[] args) {

        BinaryTreeCountNodes tree = new BinaryTreeCountNodes();

        // Creating tree
        /*
                1
               / \
              2   3
             / \
            4   5
        */

        tree.root = new Node4(1);
        tree.root.left = new Node4(2);
        tree.root.right = new Node4(3);
        tree.root.left.left = new Node4(4);
        tree.root.left.right = new Node4(5);

        int totalNodes = tree.countNodes(tree.root);

        System.out.println("Total number of nodes: " + totalNodes);
    }
}