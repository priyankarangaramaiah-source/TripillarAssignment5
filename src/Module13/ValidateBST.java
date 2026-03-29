package module13;

// Node class
class Node9 {
    int data;
    Node9 left, right;

    public Node9(int value) {
        data = value;
        left = right = null;
    }
}

public class ValidateBST {

    Node9 root;

    // Function to check if BST
    boolean isBST(Node9 node, int min, int max) {
        if (node == null)
            return true;

        if (node.data <= min || node.data >= max)
            return false;

        return isBST(node.left, min, node.data) &&
                isBST(node.right, node.data, max);
    }

    public static void main(String[] args) {

        ValidateBST tree = new ValidateBST();

        // Creating a tree
        /*
                50
               /  \
             30    70
            / \   / \
          20  40 60  80
        */

        tree.root = new Node9(50);
        tree.root.left = new Node9(30);
        tree.root.right = new Node9(70);
        tree.root.left.left = new Node9(20);
        tree.root.left.right = new Node9(40);
        tree.root.right.left = new Node9(60);
        tree.root.right.right = new Node9(80);

        if (tree.isBST(tree.root, Integer.MIN_VALUE, Integer.MAX_VALUE))
            System.out.println("Valid BST");
        else
            System.out.println("Not a BST");
    }
}