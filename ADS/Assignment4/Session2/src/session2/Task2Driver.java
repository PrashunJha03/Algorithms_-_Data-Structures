package session2;

public class Task2Driver {

    public static void main(String[] args) {

        System.out.println("=== TASK 2: AVL TREE SELF-BALANCING ===");

        AVLTree avl = new AVLTree();

        // Insert sorted keys
        System.out.println(
            "Inserting sorted keys: 10, 20, 30, 40, 50"
        );

        avl.insert(10);
        avl.insert(20);
        avl.insert(30);
        avl.insert(40);
        avl.insert(50);

        // Display sorted traversal
        avl.inorder();

        // Display root
        System.out.println(
            "Root of Balanced AVL: " +
            avl.getRootKey() + " (Expected: 20)"
        );

        // Display height
        System.out.println(
            "Height of AVL Tree: " +
            avl.getTreeHeight() +
            " (Expected: 3 vs Skewed BST height: 5)"
        );
    }
}
