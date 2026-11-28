package session2;

public class ArrayMinHeap {
	 private int[] heap;
	    private int size;

	    // Constructor
	    public ArrayMinHeap(int capacity) {
	        this.heap = new int[capacity];
	        this.size = 0;
	    }

	    // Formulaic index calculations
	    private int parent(int i) {
	        return (i - 1) / 2;
	    }

	    private int leftChild(int i) {
	        return 2 * i + 1;
	    }

	    private int rightChild(int i) {
	        return 2 * i + 2;
	    }

	    // Swap two elements
	    private void swap(int i, int j) {
	        int temp = heap[i];
	        heap[i] = heap[j];
	        heap[j] = temp;
	    }

	    // Insert element into Min-Heap
	    public void insert(int val) {

	        if (size == heap.length) {
	            throw new IllegalStateException("Heap is full!");
	        }

	        heap[size] = val;

	        siftUp(size);

	        size++;
	    }

	    // Move element upward to maintain Min-Heap property
	    private void siftUp(int i) {

	        while (i > 0 && heap[i] < heap[parent(i)]) {

	            swap(i, parent(i));

	            i = parent(i);
	        }
	    }

	    // Extract minimum element
	    public int extractMin() {

	        if (size == 0) {
	            throw new IllegalStateException("Heap is empty!");
	        }

	        int min = heap[0];

	        heap[0] = heap[size - 1];

	        size--;

	        if (size > 0) {
	            siftDown(0);
	        }

	        return min;
	    }

	    // Move element downward to maintain Min-Heap property
	    private void siftDown(int i) {

	        int smallest = i;

	        int left = leftChild(i);
	        int right = rightChild(i);

	        // Check left child
	        if (left < size && heap[left] < heap[smallest]) {
	            smallest = left;
	        }

	        // Check right child
	        if (right < size && heap[right] < heap[smallest]) {
	            smallest = right;
	        }

	        // Swap if child is smaller
	        if (smallest != i) {

	            swap(i, smallest);

	            siftDown(smallest);
	        }
	    }

	    // Return minimum without removing it
	    public int peekMin() {

	        if (size == 0) {
	            throw new IllegalStateException("Heap is empty!");
	        }

	        return heap[0];
	    }

	    // Display heap array
	    public void display() {

	        System.out.print("Heap Array: [");

	        for (int i = 0; i < size; i++) {

	            System.out.print(heap[i]);

	            if (i < size - 1) {
	                System.out.print(", ");
	            }
	        }

	        System.out.println("]");
	    }

}
