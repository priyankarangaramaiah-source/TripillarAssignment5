package module13;

// Node class
class Node5 {
    int data;
    Node5 left, right;

    public Node5(int value) {
        data = value;
        left = right = null;
    }
}

public class BinarySearchTreeInsert {

    Node5 root;

    // Function to insert a node in BST
    Node5 insert(Node5 node, int value) {
        if (node == null) {
            return new Node5(value);
        }

        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    // Inorder traversal to verify BST
    void inorder(Node5 node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    public static void main(String[] args) {

        BinarySearchTreeInsert tree = new BinarySearchTreeInsert();

        // Inserting elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int val : values) {
            tree.root = tree.insert(tree.root, val);
        }

        System.out.println("Inorder Traversal (Sorted Output):");
        tree.inorder(tree.root);
    }
}