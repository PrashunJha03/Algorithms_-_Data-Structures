package session2;

public class AVLTree {
	static class Node {

        int key;
        int height;

        Node left;
        Node right;

        Node(int key) {
            this.key = key;
            this.height = 1;
        }
    }

    private Node root = null;

    // Get height of node
    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    // Get balance factor
    private int getBalance(Node n) {
        return n == null ? 0 :
            height(n.left) - height(n.right);
    }

    // Right rotation (LL Case)
    private Node rightRotate(Node y) {

        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left),
                            height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                            height(x.right)) + 1;

        return x;
    }

    // Left rotation (RR Case)
    private Node leftRotate(Node x) {

        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left),
                            height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                            height(y.right)) + 1;

        return y;
    }

    // Insert a key
    public void insert(int key) {
        root = insertRec(root, key);
    }

    // Recursive insertion with balancing
    private Node insertRec(Node node, int key) {

        // Step 1: Standard BST insertion
        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {

            node.left = insertRec(node.left, key);

        }
        else if (key > node.key) {

            node.right = insertRec(node.right, key);

        }
        else {

            // Duplicate keys are not allowed
            return node;
        }

        // Step 2: Update height
        node.height = 1 + Math.max(
            height(node.left),
            height(node.right)
        );

        // Step 3: Calculate balance factor
        int balance = getBalance(node);

        // Step 4: Handle four rotation cases

        // LL Case
        if (balance > 1 && key < node.left.key) {
            return rightRotate(node);
        }

        // RR Case
        if (balance < -1 && key > node.right.key) {
            return leftRotate(node);
        }

        // LR Case
        if (balance > 1 && key > node.left.key) {

            node.left = leftRotate(node.left);

            return rightRotate(node);
        }

        // RL Case
        if (balance < -1 && key < node.right.key) {

            node.right = rightRotate(node.right);

            return leftRotate(node);
        }

        return node;
    }

    // Get root key
    public int getRootKey() {
        return root != null ? root.key : -1;
    }

    // Get tree height
    public int getTreeHeight() {
        return height(root);
    }

    // In-order traversal
    public void inorder() {

        System.out.print("AVL In-order: ");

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
}
