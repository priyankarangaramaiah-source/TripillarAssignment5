package module12;

// Node class
class Node2 {
    int data;
    Node2 left, right;

    public Node2(int value) {
        data = value;
        left = right = null;
    }
}

public class BinaryTreePostorder {

    Node2 root;

    // Postorder Traversal
    void postorderTraversal(Node2 node) {
        if (node == null)
            return;

        postorderTraversal(node.left);   // Left
        postorderTraversal(node.right);  // Right
        System.out.print(node.data + " "); // Root
    }

    public static void main(String[] args) {

        BinaryTreePostorder tree = new BinaryTreePostorder();

        // Creating tree manually
        /*
                1
               / \
              2   3
             / \
            4   5
        */

        tree.root = new Node2(1);
        tree.root.left = new Node2(2);
        tree.root.right = new Node2(3);
        tree.root.left.left = new Node2(4);
        tree.root.left.right = new Node2(5);

        System.out.println("Postorder Traversal:");
        tree.postorderTraversal(tree.root);
    }
}