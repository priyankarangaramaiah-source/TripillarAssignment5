package module13;

// Node class
class Node8 {
    int data;
    Node8 left, right;

    public Node8(int value) {
        data = value;
        left = right = null;
    }
}

public class BSTDelete {

    Node8 root;

    // Insert function (to build BST)
    Node8 insert(Node8 node, int value) {
        if (node == null)
            return new Node8(value);

        if (value < node.data)
            node.left = insert(node.left, value);
        else if (value > node.data)
            node.right = insert(node.right, value);

        return node;
    }

    // Find minimum (used in deletion)
    Node8 findMin(Node8 node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    // Delete function
    Node8 delete(Node8 node, int key) {
        if (node == null)
            return null;

        // Step 1: Search for the node
        if (key < node.data) {
            node.left = delete(node.left, key);
        } else if (key > node.data) {
            node.right = delete(node.right, key);
        } else {
            // Node found

            // Case 1: No child
            if (node.left == null && node.right == null)
                return null;

            // Case 2: One child
            if (node.left == null)
                return node.right;
            else if (node.right == null)
                return node.left;

            // Case 3: Two children
            Node8 temp = findMin(node.right); // inorder successor
            node.data = temp.data;
            node.right = delete(node.right, temp.data);
        }

        return node;
    }

    // Inorder traversal (to verify)
    void inorder(Node8 node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    public static void main(String[] args) {

        BSTDelete tree = new BSTDelete();

        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            tree.root = tree.insert(tree.root, val);
        }

        System.out.println("Before Deletion:");
        tree.inorder(tree.root);

        tree.root = tree.delete(tree.root, 50); // delete node

        System.out.println("\nAfter Deletion:");
        tree.inorder(tree.root);
    }
}