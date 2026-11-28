package co.hash;

public class Deletion {
	
    int[] table = new int[10];

    // Delete operation
    void delete(int key) {

        int index = key % 10;
        int start = index;

        while (table[index] != -1) {

            if (table[index] == key) {
                table[index] = -2;
                System.out.println(key + " deleted");
                return;
            }

            index = (index + 1) % 10;

            if (index == start)
                break;
        }

        System.out.println("Element not found");
    }
    
    

    public static void main(String[] args) {

       Deletion d = new Deletion();

        // Initialize table
        for (int i = 0; i < 10; i++)
            d.table[i] = -1;

        // Insert elements manually
        d.table[5] = 25;
        d.table[6] = 36;
        d.table[7] = 15;

        // Delete element
        d.delete(15);
        

    }
}

