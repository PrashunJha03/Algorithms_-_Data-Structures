package co.hash;

public class Insertion {

	int size = 10;
    int[] table = new int[size];

    
    Insertion() {
        for (int i = 0; i < size; i++) {
            table[i] = -1;
        }
    }

    // Hash function
    int hashFunction(int key) {
        return key % size;
    }

    // Insert element
    void insert(int key) {

        int index = hashFunction(key);

        // Handle collision using linear probing
        while (table[index] != -1) {
            index = (index + 1) % size;
        }

        table[index] = key;

        System.out.println(
            key + " inserted at index " + index
        );
    }
    

    void display() {
        System.out.println("\nHash Table:");

        for (int i = 0; i < size; i++) {
            System.out.println(
                "Index " + i + " : " + table[i]
            );
        }
    }
    
    
    public static void main(String[] args) {

        Insertion i = new Insertion();

        i.insert(25);
        i.insert(36);
        i.insert(42);
        i.insert(15);
        i.insert(18);

        i.display();
    }
}

