import java.util.*;
import java.util.stream.*;

public class WordFrequencyAnalyser {

    // Count word frequencies Method
    public static Map<String, Long> countWordFrequencies(String text) {
        // Convert to lowercase, split by non-word characters, then stream
        return Arrays.stream(text.toLowerCase().split("\\W+"))
                .filter(word -> !word.isEmpty())  // remove empty strings
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
    }


    // Get top N frequent words Method
    public static List<String> getTopWords(Map<String, Long> wordCounts, int topN) {
        return wordCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder())) // sort descending
                .limit(topN)
                .map(Map.Entry::getKey)//remove count and get only the word
                .collect(Collectors.toList());
    }

    // Sorted list using binary search Method
    public static boolean binarySearchWord(List<String> sortedWords, String word) {
        int left = 0;
        int right = sortedWords.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = sortedWords.get(mid).compareTo(word);
            if (cmp == 0) {
                return true;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}