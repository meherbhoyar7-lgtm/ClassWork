import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

// --- 1. The Strategy Interface ---
// Think of this as a plug. We can plug in different calculators later.
interface SimilarityMetric {
    double calculate(Map<String, Integer> docA, Map<String, Integer> docB);
    String getName();
}

// --- 2. The Math (Cosine Similarity) ---
// This is the standard way to check text similarity.
class CosineMetric implements SimilarityMetric {
    @Override
    public String getName() { return "Cosine Similarity"; }

    @Override
    public double calculate(Map<String, Integer> docA, Map<String, Integer> docB) {
        // Step 1: Find the "Dot Product" (The overlap)
        // We only care about words that appear in BOTH documents.
        double dotProduct = 0.0;

        // Loop through the smaller document to save time
        Set<String> keysToCheck = (docA.size() < docB.size()) ? docA.keySet() : docB.keySet();

        for (String word : keysToCheck) {
            if (docA.containsKey(word) && docB.containsKey(word)) {
                // Multiply frequency in A by frequency in B
                dotProduct += docA.get(word) * docB.get(word);
            }
        }

        // Step 2: Calculate the "Magnitude" (The total length/size of the vectors)
        double magnitudeA = getMagnitude(docA);
        double magnitudeB = getMagnitude(docB);

        // Step 3: The Formula
        if (magnitudeA == 0 || magnitudeB == 0) return 0.0; // Avoid dividing by zero
        return dotProduct / (magnitudeA * magnitudeB);
    }

    // Helper to calculate vector length
    private double getMagnitude(Map<String, Integer> wordMap) {
        double sumSquare = 0.0;
        for (int count : wordMap.values()) {
            sumSquare += Math.pow(count, 2);
        }
        return Math.sqrt(sumSquare);
    }
}

// --- 3. The Document Blueprint (Template Pattern) ---
abstract class Document {
    protected String filename;
    protected String content;
    protected Map<String, Integer> wordCounts = new HashMap<>();

    public Document(String filename) {
        this.filename = filename;
    }

    // This is the "Recipe". Every document MUST follow these steps.
    public final void prepare() throws IOException {
        loadContent();    // Step 1: Read the file
        tokenize();       // Step 2: Turn text into a word count map
    }

    protected abstract void loadContent() throws IOException;

    private void tokenize() {
        // Regex: Split by anything that isn't a letter/number (spaces, punctuation)
        String[] words = content.toLowerCase().split("\\W+");

        for (String word : words) {
            if (!word.isEmpty()) {
                wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
            }
        }
    }

    public String getFilename() { return filename; }
    public Map<String, Integer> getWordCounts() { return wordCounts; }
}

// --- 4. Handling Real Files ---
class TextFileDocument extends Document {
    private File file;

    public TextFileDocument(File file) {
        super(file.getName());
        this.file = file;
    }

    @Override
    protected void loadContent() throws IOException {
        // Read the whole file into a string
        this.content = new String(Files.readAllBytes(file.toPath()));
    }
}

// --- 5. The "Brain" of the App ---
class PlagiarismEngine {
    private List<Document> library = new ArrayList<>();
    private SimilarityMetric metric;

    public PlagiarismEngine(SimilarityMetric metric) {
        this.metric = metric;
    }

    public void loadFilesFromFolder(String folderPath) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("⚠️  No .txt files found in " + folderPath);
            return;
        }

        for (File f : files) {
            try {
                Document doc = new TextFileDocument(f);
                doc.prepare(); // Parse the file immediately
                library.add(doc);
                System.out.println("✅ Loaded: " + f.getName());
            } catch (IOException e) {
                System.out.println("❌ Failed to read: " + f.getName());
            }
        }
    }

    public void runComparison() {
        System.out.println("\n--- 🔍 Comparing Documents ---");

        // Compare every file against every OTHER file
        for (int i = 0; i < library.size(); i++) {
            for (int j = i + 1; j < library.size(); j++) {
                Document doc1 = library.get(i);
                Document doc2 = library.get(j);

                double score = metric.calculate(doc1.getWordCounts(), doc2.getWordCounts());
                double percentage = score * 100;

                System.out.printf("[%s] vs [%s] -> %.2f%% Match\n",
                        doc1.getFilename(), doc2.getFilename(), percentage);

                if (percentage > 50.0) {
                    System.out.println("   🚩 ALERT: Potential Plagiarism Detected!");
                }
            }
        }
    }
}

// --- 6. Main App ---
public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        PlagiarismEngine engine = new PlagiarismEngine(new CosineMetric());

        System.out.println("=== 🕵️‍♂️ Simple Plagiarism Checker ===");
        System.out.print("Enter the folder path containing .txt files: ");

        String path = scanner.nextLine();

        engine.loadFilesFromFolder(path);
        engine.runComparison();

        System.out.println("\nDone! Check the console for flags.");
    }
}
