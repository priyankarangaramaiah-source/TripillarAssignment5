// Node class
class Node {
    int data;
    Node left, right;

    public Node(int value) {
        data = value;
        left = right = null;
    }
}

public class BinaryTreeInorder {

    Node root;

    // Inorder Traversal
    void inorderTraversal(Node node) {
        if (node == null)
            return;

        inorderTraversal(node.left);   // Left
        System.out.print(node.data + " "); // Root
        inorderTraversal(node.right);  // Right
    }

    public static void main(String[] args) {

        BinaryTreeInorder tree = new BinaryTreeInorder();

        // Creating tree manually
        /*
                1
               / \
              2   3
             / \
            4   5
        */

        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.println("Inorder Traversal:");
        tree.inorderTraversal(tree.root);
    }
}