package bst;

public class Task1Driver {
	 public static void main(String[] args) {

	        System.out.println("=== TASK 1: BST INSERTION, SEARCH & TRAVERSALS ===");

	        BinarySearchTree bst = new BinarySearchTree();

	        // Insert elements
	        int[] keys = {50, 30, 70, 20, 40, 60, 80};

	        for (int k : keys) {
	            bst.insert(k);
	        }

	        // Display traversals
	        bst.inorder();
	        bst.preorder();

	        // Test search
	        System.out.println("Search 40: " + bst.search(40));
	        System.out.println("Search 99: " + bst.search(99));
	    }
}
