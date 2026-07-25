import java.util.*;
import java.io.*;

public class Plagiarism {

    // Convert a text to a frequency map (word vector)
    private static Map<String, Integer> getWordFreq(String text) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : text.toLowerCase().split("\\W+")) {
            if (!word.isEmpty()) {
                freq.put(word, freq.getOrDefault(word, 0) + 1);
            }
        }
        return freq;
    }

    // Compute cosine similarity between two frequency maps
    private static double cosineSimilarity(Map<String, Integer> v1, Map<String, Integer> v2) {
        Set<String> allWords = new HashSet<>();
        allWords.addAll(v1.keySet());
        allWords.addAll(v2.keySet());

        int dotProduct = 0, norm1 = 0, norm2 = 0;
        for (String word : allWords) {
            int x = v1.getOrDefault(word, 0);
            int y = v2.getOrDefault(word, 0);
            dotProduct += x * y;
            norm1 += x * x;
            norm2 += y * y;
        }
        return (norm1 > 0 && norm2 > 0) ? (dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2))) : 0.0;
    }

    public static void main(String[] args) throws IOException {
        // Read texts from two files or directly as strings
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter first text/file path:");
        String first = br.readLine();
        if (new File(first).exists()) first = new String(Files.readAllBytes(new File(first).toPath()));

        System.out.println("Enter second text/file path:");
        String second = br.readLine();
        if (new File(second).exists()) second = new String(Files.readAllBytes(new File(second).toPath()));

        Map<String, Integer> freq1 = getWordFreq(first);
        Map<String, Integer> freq2 = getWordFreq(second);

        double similarity = cosineSimilarity(freq1, freq2);
        System.out.printf("Cosine Similarity: %.4f\n", similarity);
        System.out.printf("Plagiarism Percentage: %.2f%%\n", similarity * 100);
    }
}
