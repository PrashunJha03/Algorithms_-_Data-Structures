package session2;

public class Task1Driver {
	 public static void main(String[] args) {

	        System.out.println("=== TASK 1: ARRAY-BASED MIN-HEAP ===");

	        ArrayMinHeap minHeap = new ArrayMinHeap(10);

	        // Insert elements
	        minHeap.insert(30);
	        minHeap.insert(10);
	        minHeap.insert(50);
	        minHeap.insert(5);
	        minHeap.insert(20);

	        minHeap.display();

	        // Extract minimum elements
	        System.out.println("Extracted Min: " + minHeap.extractMin());

	        minHeap.display();

	        System.out.println("Extracted Min: " + minHeap.extractMin());

	        minHeap.display();

	        // Peek minimum
	        System.out.println("Peek Current Min: " + minHeap.peekMin());
	    }
}
