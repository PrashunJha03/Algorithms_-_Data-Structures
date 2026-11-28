package hashing;

public class SimpleLinearProbingMap {
	static class Entry {

        int key;
        String value;

        Entry(int key, String value) {

            this.key = key;
            this.value = value;
        }
    }

    // Sentinel object representing deleted entries
    private static final Entry TOMBSTONE =
        new Entry(Integer.MIN_VALUE, "<DELETED>");

    private final Entry[] table;
    private final int capacity;
    private int size;

    public SimpleLinearProbingMap(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                "Capacity must be positive"
            );
        }

        this.capacity = capacity;
        this.table = new Entry[capacity];
        this.size = 0;
    }

    private int hash(int key) {

        return Math.floorMod(key, capacity);
    }

    /**
     * Inserts or updates a key-value pair.
     */
    public void put(int key, String value) {

        int index = hash(key);

        int firstTombstone = -1;

        for (int i = 0; i < capacity; i++) {

            int probeIndex = (index + i) % capacity;

            Entry slot = table[probeIndex];

            // Empty slot found
            if (slot == null) {

                int target = (firstTombstone != -1)
                        ? firstTombstone
                        : probeIndex;

                table[target] = new Entry(key, value);

                size++;

                return;
            }

            // Remember first deleted slot
            if (slot == TOMBSTONE) {

                if (firstTombstone == -1) {

                    firstTombstone = probeIndex;
                }
            }

            // Update existing key
            else if (slot.key == key) {

                slot.value = value;

                return;
            }
        }

        // Reuse tombstone if available
        if (firstTombstone != -1) {

            table[firstTombstone] =
                new Entry(key, value);

            size++;

            return;
        }

        throw new IllegalStateException("Table is full");
    }

    /**
     * Searches for a key.
     */
    public String get(int key) {

        int index = hash(key);

        for (int i = 0; i < capacity; i++) {

            int probeIndex = (index + i) % capacity;

            Entry slot = table[probeIndex];

            // Stop when an empty slot is encountered
            if (slot == null) {

                return null;
            }

            // Skip tombstones and check normal entries
            if (slot != TOMBSTONE && slot.key == key) {

                return slot.value;
            }
        }

        return null;
    }

    /**
     * Removes an entry using Tombstone deletion.
     */
    public boolean remove(int key) {

        int index = hash(key);

        for (int i = 0; i < capacity; i++) {

            int probeIndex = (index + i) % capacity;

            Entry slot = table[probeIndex];

            // Key does not exist
            if (slot == null) {

                return false;
            }

            // Found the key
            if (slot != TOMBSTONE && slot.key == key) {

                table[probeIndex] = TOMBSTONE;

                size--;

                return true;
            }
        }

        return false;
    }

    /**
     * Displays the hash table.
     */
    public void display() {

        System.out.println(
            "--- Table State (Size: "
            + size + "/" + capacity + ") ---"
        );

        for (int i = 0; i < capacity; i++) {

            if (table[i] == null) {

                System.out.println(
                    "Slot " + i + ": [ EMPTY ]"
                );
            }

            else if (table[i] == TOMBSTONE) {

                System.out.println(
                    "Slot " + i + ": [ TOMBSTONE ]"
                );
            }

            else {

                System.out.println(
                    "Slot " + i + ": ["
                    + table[i].key + " => "
                    + table[i].value + "]"
                );
            }
        }
    }
}
