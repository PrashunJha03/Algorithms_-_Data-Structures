package task1;

public class CircularQueue {
    private String[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public CircularQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new String[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return size == capacity;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Insert an item into the circular queue
    public boolean enqueue(String item) {
        if (isFull()) {
            System.out.println("Queue is full! Cannot enqueue: " + item);
            return false;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = item;
        size++;

        System.out.println("Enqueued: " + item);
        return true;
    }

    // Remove an item from the circular queue
    public String dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue.");
            return null;
        }

        String item = queue[front];
        queue[front] = null;
        front = (front + 1) % capacity;
        size--;

        System.out.println("Dequeued: " + item);
        return item;
    }

    // View the front item without removing it
    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return queue[front];
    }

    // Display queue elements in FIFO order
    public void display() {
        System.out.print("Queue [front=" + front +
                         ", rear=" + rear +
                         ", size=" + size + "]: [");

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;

            System.out.print(queue[index]);

            if (i < size - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
