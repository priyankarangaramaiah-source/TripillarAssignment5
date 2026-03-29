package module12;

// Node class
class Node3 {
    int data;
    Node3 left, right;

    public Node3(int value) {
        data = value;
        left = right = null;
    }
}

public class BinaryTreeHeight {

    Node3 root;

    // Function to find height
    int findHeight(Node3 node) {
        if (node == null)
            return -1; // if counting edges (use 0 if counting nodes)

        int leftHeight = findHeight(node.left);
        int rightHeight = findHeight(node.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static void main(String[] args) {

        BinaryTreeHeight tree = new BinaryTreeHeight();

        // Creating tree
        /*
                1
               / \
              2   3
             / \
            4   5
        */

        tree.root = new Node3(1);
        tree.root.left = new Node3(2);
        tree.root.right = new Node3(3);
        tree.root.left.left = new Node3(4);
        tree.root.left.right = new Node3(5);

        int height = tree.findHeight(tree.root);

        System.out.println("Height of the tree: " + height);
    }
}