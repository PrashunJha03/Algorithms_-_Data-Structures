package rehashing;

public class SimpleRehashingMap {
	 static class Entry {

	        int key;
	        String value;

	        Entry(int key, String value) {
	            this.key = key;
	            this.value = value;
	        }
	    }

	    private Entry[] table;
	    private int capacity;
	    private int size;

	    private static final double MAX_LOAD_FACTOR = 0.75;

	    public SimpleRehashingMap(int initialCapacity) {

	        if (initialCapacity <= 0) {
	            throw new IllegalArgumentException(
	                "Capacity must be positive"
	            );
	        }

	        this.capacity = initialCapacity;
	        this.table = new Entry[capacity];
	        this.size = 0;
	    }

	    private int hash(int key, int cap) {

	        return Math.floorMod(key, cap);
	    }

	    /**
	     * Inserts or updates a key-value pair.
	     */
	    public void put(int key, String value) {

	        // First check whether key already exists.
	        // Updating an existing key should not trigger rehashing.
	        int index = hash(key, capacity);

	        for (int i = 0; i < capacity; i++) {

	            int probe = (index + i) % capacity;

	            if (table[probe] == null) {
	                break;
	            }

	            if (table[probe].key == key) {

	                table[probe].value = value;
	                return;
	            }
	        }

	        // Check load factor before inserting a new key.
	        if ((double) (size + 1) / capacity
	                >= MAX_LOAD_FACTOR) {

	            rehash();
	        }

	        // Calculate index using updated capacity.
	        index = hash(key, capacity);

	        // Linear probing
	        for (int i = 0; i < capacity; i++) {

	            int probe = (index + i) % capacity;

	            if (table[probe] == null) {

	                table[probe] = new Entry(key, value);

	                size++;

	                return;
	            }
	        }

	        throw new IllegalStateException("Table is full");
	    }

	    /**
	     * Doubles capacity and reinserts existing entries.
	     */
	    private void rehash() {

	        int oldCapacity = capacity;

	        Entry[] oldTable = table;

	        // Double capacity
	        capacity = oldCapacity * 2;

	        // Allocate new array
	        table = new Entry[capacity];

	        // Reset size
	        size = 0;

	        System.out.println(
	            ">> Rehashing: capacity doubled from "
	            + oldCapacity + " to " + capacity
	        );

	        // Reinsert all existing entries
	        for (int i = 0; i < oldCapacity; i++) {

	            if (oldTable[i] != null) {

	                put(oldTable[i].key, oldTable[i].value);
	            }
	        }
	    }

	    /**
	     * Retrieves value associated with key.
	     */
	    public String get(int key) {

	        int index = hash(key, capacity);

	        for (int i = 0; i < capacity; i++) {

	            int probe = (index + i) % capacity;

	            if (table[probe] == null) {

	                return null;
	            }

	            if (table[probe].key == key) {

	                return table[probe].value;
	            }
	        }

	        return null;
	    }

	    /**
	     * Displays hash table.
	     */
	    public void display() {

	        System.out.println(
	            "Table (Size: " + size
	            + ", Capacity: " + capacity
	            + ", LF: "
	            + String.format("%.2f",
	                (double) size / capacity)
	            + "):"
	        );

	        for (int i = 0; i < capacity; i++) {

	            if (table[i] != null) {

	                System.out.println(
	                    " Slot " + i + ": ["
	                    + table[i].key + " => "
	                    + table[i].value + "]"
	                );
	            }
	        }
	    }
}
