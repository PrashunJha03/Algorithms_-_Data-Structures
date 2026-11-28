package bst;

public class BinarySearchTree {

	static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
            this.left = null;
            this.right = null;
        }
    }

    private Node root = null;

    // Insert a key into BST
    public void insert(int key) {
        root = insertRec(root, key);
    }

    // Recursive insertion
    private Node insertRec(Node node, int key) {

        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insertRec(node.left, key);
        }
        else if (key > node.key) {
            node.right = insertRec(node.right, key);
        }

        return node;
    }

    // Search for a key
    public boolean search(int key) {

        Node curr = root;

        while (curr != null) {

            if (key == curr.key) {
                return true;
            }

            if (key < curr.key) {
                curr = curr.left;
            }
            else {
                curr = curr.right;
            }
        }

        return false;
    }

    // In-order traversal
    public void inorder() {
        System.out.print("In-order: ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {

        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.key + " ");
            inorderRec(node.right);
        }
    }

    // Pre-order traversal
    public void preorder() {
        System.out.print("Pre-order: ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {

        if (node != null) {
            System.out.print(node.key + " ");
            preorderRec(node.left);
            preorderRec(node.right);
        }
    }

    // Delete a key from BST
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    // Recursive deletion
    private Node deleteRec(Node node, int key) {

        // Base case
        if (node == null) {
            return null;
        }

        // Search in left subtree
        if (key < node.key) {
            node.left = deleteRec(node.left, key);
        }

        // Search in right subtree
        else if (key > node.key) {
            node.right = deleteRec(node.right, key);
        }

        // Node found
        else {

            // Case 1: Leaf node (0 children)
            if (node.left == null && node.right == null) {
                return null;
            }

            // Case 2: Only right child
            if (node.left == null) {
                return node.right;
            }

            // Case 2: Only left child
            if (node.right == null) {
                return node.left;
            }

            // Case 3: Two children

            // Find minimum node in right subtree
            Node successor = findMin(node.right);

            // Replace current key with successor key
            node.key = successor.key;

            // Delete successor from right subtree
            node.right = deleteRec(node.right, successor.key);
        }

        return node;
    }

    // Find minimum node
    private Node findMin(Node node) {

        while (node.left != null) {
            node = node.left;
        }

        return node;
    }
}
