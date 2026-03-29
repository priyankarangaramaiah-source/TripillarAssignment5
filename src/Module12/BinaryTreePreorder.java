class Node1 {
    int data;
    Node1 left, right;

    public Node1(int value) {
        data = value;
        left = right = null;
    }
}

public class BinaryTreePreorder {

    Node1 root;

    // Preorder Traversal
    void preorderTraversal(Node1 node) {
        if (node == null)
            return;

        System.out.print(node.data + " "); // Root
        preorderTraversal(node.left);      // Left
        preorderTraversal(node.right);     // Right
    }

    public static void main(String[] args) {

        BinaryTreePreorder tree = new BinaryTreePreorder();

        // Creating tree manually
        /*
                1
               / \
              2   3
             / \
            4   5
        */

        tree.root = new Node1(1);
        tree.root.left = new Node1(2);
        tree.root.right = new Node1(3);
        tree.root.left.left = new Node1(4);
        tree.root.left.right = new Node1(5);

        System.out.println("Preorder Traversal:");
        tree.preorderTraversal(tree.root);
    }
}