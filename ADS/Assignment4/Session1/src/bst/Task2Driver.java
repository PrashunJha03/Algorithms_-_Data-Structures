package bst;

public class Task2Driver {
	public static void main(String[] args) {

        System.out.println("=== TASK 2: BST DELETIONS (LEAF, 1-CHILD, 2-CHILDREN) ===");

        BinarySearchTree bst = new BinarySearchTree();

        int[] keys = {50, 30, 70, 20, 40, 60, 80};

        for (int k : keys) {
            bst.insert(k);
        }

        // Case 1: Delete leaf node
        System.out.println("Deleting Leaf (20):");
        bst.delete(20);
        bst.inorder();

        // Case 2: Delete node with one child
        System.out.println("Deleting Node with 1 Child (30):");
        bst.delete(30);
        bst.inorder();

        // Case 3: Delete node with two children
        System.out.println("Deleting Node with 2 Children (50 - Root):");
        bst.delete(50);
        bst.inorder();
        bst.preorder();
    }
}
