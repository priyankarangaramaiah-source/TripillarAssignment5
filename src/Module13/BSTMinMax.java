package module13;

// Node class
class Node7 {
    int data;
    Node7 left, right;

    public Node7(int value) {
        data = value;
        left = right = null;
    }
}

public class BSTMinMax {

    Node7 root;

    // Insert function (to build BST)
    Node7 insert(Node7 node, int value) {
        if (node == null)
            return new Node7(value);

        if (value < node.data)
            node.left = insert(node.left, value);
        else if (value > node.data)
            node.right = insert(node.right, value);

        return node;
    }

    // Find Minimum (leftmost node)
    int findMin(Node7 node) {
        if (node == null)
            throw new RuntimeException("Tree is empty");

        while (node.left != null) {
            node = node.left;
        }
        return node.data;
    }

    // Find Maximum (rightmost node)
    int findMax(Node7 node) {
        if (node == null)
            throw new RuntimeException("Tree is empty");

        while (node.right != null) {
            node = node.right;
        }
        return node.data;
    }

    public static void main(String[] args) {

        BSTMinMax tree = new BSTMinMax();

        // Insert elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            tree.root = tree.insert(tree.root, val);
        }

        System.out.println("Minimum value: " + tree.findMin(tree.root));
        System.out.println("Maximum value: " + tree.findMax(tree.root));
    }
}