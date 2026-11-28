package rehashing;

import java.util.HashMap;
import java.util.Map;

public class WordFrequencyAnalyzer {
	/**
     * Counts the frequency of each word.
     */
    public static Map<String, Integer> countWords(String text) {

        Map<String, Integer> freq = new HashMap<>();

        if (text == null || text.trim().isEmpty()) {
            return freq;
        }

        // Convert text to lowercase and remove punctuation
        String cleaned = text.toLowerCase()
                .replaceAll("[^a-zA-Z0-9 ]", "");

        // Split text into words
        String[] words = cleaned.trim().split("\\s+");

        // Count word frequencies
        for (String word : words) {

            if (!word.isEmpty()) {

                freq.put(
                    word,
                    freq.getOrDefault(word, 0) + 1
                );
            }
        }

        return freq;
    }

    /**
     * Finds the most frequently occurring word.
     */
    public static String findMostFrequent(
            Map<String, Integer> freq) {

        if (freq == null || freq.isEmpty()) {
            return "";
        }

        String mostFrequentWord = "";

        int maxCount = 0;

        // Find word with highest frequency
        for (Map.Entry<String, Integer> entry
                : freq.entrySet()) {

            if (entry.getValue() > maxCount) {

                maxCount = entry.getValue();

                mostFrequentWord = entry.getKey();
            }
        }

        return mostFrequentWord
                + " (" + maxCount + " times)";
    }
}
