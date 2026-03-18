import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public static void main(String[] args) {
    String paragraph = "Java is great. Java is versatile. Learning Java streams is fun. " +
            "Streams help in data processing.";

    // Count word frequencies
    Map<String, Long> wordCounts = WordFrequencyAnalyser.countWordFrequencies(paragraph);
    System.out.println("Word Frequencies: " + wordCounts);

    // Get top 5 words
    List<String> topWords = WordFrequencyAnalyser.getTopWords(wordCounts, 5);
    System.out.println("Top 5 Words: " + topWords);

    // Prepare sorted word list for binary search
    List<String> sortedWords = wordCounts.keySet().stream()
            .sorted()
            .collect(Collectors.toList());
    System.out.println("Sorted Words: " + sortedWords);

    // Check word exists using binary search
    String wordToCheck = "java";
    boolean exists = WordFrequencyAnalyser.binarySearchWord(sortedWords, wordToCheck);
    System.out.println("Does '" + wordToCheck + "' exist? " + exists);
}