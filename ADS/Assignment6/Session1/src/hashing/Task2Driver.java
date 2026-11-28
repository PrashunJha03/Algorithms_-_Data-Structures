package hashing;

public class Task2Driver {
	 public static void main(String[] args) {

	        System.out.println(
	            "=== TASK 2: LINEAR PROBING WITH DELETION ==="
	        );

	        SimpleLinearProbingMap map =
	            new SimpleLinearProbingMap(7);

	        // Insert first element
	        System.out.println(
	            "Inserting (10, \"Alice\")..."
	        );

	        map.put(10, "Alice");

	        // Insert second element
	        System.out.println(
	            "Inserting (17, \"Bob\") -> "
	            + "Collides at slot 3, placed at slot 4"
	        );

	        map.put(17, "Bob");

	        // Insert third element
	        System.out.println(
	            "Inserting (24, \"Charlie\") -> "
	            + "Collides at slot 3 & 4, placed at slot 5"
	        );

	        map.put(24, "Charlie");

	        // Insert fourth element
	        System.out.println(
	            "Inserting (2, \"Diana\") -> Placed at slot 2"
	        );

	        map.put(2, "Diana");

	        map.display();

	        // Delete middle collided key
	        System.out.println(
	            "\nDeleting key 17 "
	            + "(Slot 4 marked as TOMBSTONE)..."
	        );

	        boolean removed = map.remove(17);

	        System.out.println("Removed 17: " + removed);

	        map.display();

	        // Retrieval verification
	        System.out.println(
	            "\n--- Retrieval Verification ---"
	        );

	        System.out.println("get(10): " + map.get(10));

	        System.out.println("get(17): " + map.get(17));

	        System.out.println("get(24): " + map.get(24));

	        // Insert new element to reuse tombstone
	        System.out.println(
	            "\nInserting (31, \"Eve\") -> "
	            + "Hashes to 3, reuses TOMBSTONE at slot 4..."
	        );

	        map.put(31, "Eve");

	        map.display();

	        System.out.println("get(31): " + map.get(31));
	    }
}
