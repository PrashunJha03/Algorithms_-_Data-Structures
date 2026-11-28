package hashing;

public class SimpleHashFunctions {
	/**
     * Integer Modular Hashing.
     * Maps integer key to a valid table index.
     */
    public static int hashInt(int key, int tableSize) {

        if (tableSize <= 0) {
            throw new IllegalArgumentException(
                "Table size must be positive"
            );
        }

        return Math.floorMod(key, tableSize);
    }

    /**
     * String Polynomial Rolling Hash.
     * Uses Horner's Rule with multiplier 31.
     */
    public static int hashString(String key, int tableSize) {

        if (key == null) {
            throw new IllegalArgumentException(
                "Key cannot be null"
            );
        }

        if (tableSize <= 0) {
            throw new IllegalArgumentException(
                "Table size must be positive"
            );
        }

        int hash = 0;

        for (int i = 0; i < key.length(); i++) {

            hash = hash * 31 + key.charAt(i);
        }

        return Math.floorMod(hash, tableSize);
    }
}
