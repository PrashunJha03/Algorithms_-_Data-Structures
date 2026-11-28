package co.node;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {
	
	static class Node{
	
	int data;
	Node left;
	Node right;
	public Node(int data) {
		
		this.data = data;
		left = null;
		right = null;
	}
}
	
	  // Inorder Traversal (Left->Root->Right)
    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    
    	// PreOrder Traversal (Root->Left->Right)
    static void preOrder(Node root)
    {
    	if(root == null) {
    		return;
    	}
    	System.out.print(root.data + " ");
    	preOrder(root.left);
    	preOrder(root.right);
    }
    
    	//PostOrder Traversal (Left->Right->Root)
    static void postOrder(Node root)
    {
    	if(root == null) {
    		return;
    	}
    	 postOrder(root.left);
         postOrder(root.right);
         System.out.print(root.data + " ");
    }
    
    	// Level Order Traversal (BFS)
    static void levelOrder(Node root)
    {
    	if(root == null)
    	{
    		return;
    	}
    	Queue<Node> q = new LinkedList<>();
    	
    	q.add(root);
    	while (!q.isEmpty())
    	{
    		Node current = q.poll();
    		System.out.print(current.data + " ");
    		if(current.left != null)
    		{
    			q.add(current.left);
    		}
    		
    		if(current.right != null)
    		{
    			q.add(current.right);
    		}
    	}
    }
	
	public static void main(String[] args) {
		Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);
		
		 System.out.print("Inorder : ");
	        inorder(root);
	        System.out.println();
	     System.out.print("Preorder : ");
	        preOrder(root);
	        System.out.println();
	     System.out.print("Postorder : ");
	        postOrder(root);
	        System.out.println();
	     System.out.print("Level Order : ");
	        levelOrder(root);
	}
}
