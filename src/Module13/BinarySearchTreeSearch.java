package module13;

// Node class
class Node6 {
    int data;
    Node6 left, right;

    public Node6(int value) {
        data = value;
        left = right = null;
    }
}

public class BinarySearchTreeSearch {

    Node6 root;

    // Function to search a key in BST
    boolean search(Node6 node, int key) {
        if (node == null)
            return false;

        if (key == node.data)
            return true;

        if (key < node.data)
            return search(node.left, key);
        else
            return search(node.right, key);
    }

    // Insert (for building the tree)
    Node6 insert(Node6 node, int value) {
        if (node == null)
            return new Node6(value);

        if (value < node.data)
            node.left = insert(node.left, value);
        else if (value > node.data)
            node.right = insert(node.right, value);

        return node;
    }

    public static void main(String[] args) {

        BinarySearchTreeSearch tree = new BinarySearchTreeSearch();

        // Build BST
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            tree.root = tree.insert(tree.root, val);
        }

        int key = 40;

        if (tree.search(tree.root, key))
            System.out.println("Key " + key + " found in BST");
        else
            System.out.println("Key " + key + " not found in BST");
    }
}