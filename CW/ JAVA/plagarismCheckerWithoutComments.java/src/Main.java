import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class UnreadableFileException extends Exception
{
    public UnreadableFileException(String message)
    {
        super(message);
    }
}

// Strategy Pattern Interface
interface SimilarityMetric
{
    double calculate(Map<String, Integer> docA, Map<String, Integer> docB);
    String getName();
}

// Concrete Strategy: Cosine Similarity
class CosineMetric implements SimilarityMetric
{
    @Override
    public String getName() { return "Cosine Similarity"; }

    @Override
    public double calculate(Map<String, Integer> docA, Map<String, Integer> docB)
    {
        double dotProduct = 0.0;
        Set<String> keys = (docA.size() < docB.size()) ? docA.keySet() : docB.keySet();

        for (String key : keys)
        {
            if (docA.containsKey(key) && docB.containsKey(key))
            {
                dotProduct += docA.get(key) * docB.get(key);
            }
        }

        double magnitudeA = calculateMagnitude(docA);
        double magnitudeB = calculateMagnitude(docB);

        if (magnitudeA == 0 || magnitudeB == 0) return 0.0;
        return dotProduct / (magnitudeA * magnitudeB);
    }

    private double calculateMagnitude(Map<String, Integer> vector)
    {
        double sumSquare = 0.0;
        for (int value : vector.values())
        {
            sumSquare += Math.pow(value, 2);
        }
        return Math.sqrt(sumSquare);
    }
}

// Concrete Strategy: Jaccard Similarity
class JaccardMetric implements SimilarityMetric
{
    @Override
    public String getName() { return "Jaccard Index"; }

    @Override
    public double calculate(Map<String, Integer> docA, Map<String, Integer> docB)
    {
        Set<String> union = new HashSet<>(docA.keySet());
        union.addAll(docB.keySet());

        Set<String> intersection = new HashSet<>(docA.keySet());
        intersection.retainAll(docB.keySet());

        if (union.isEmpty()) return 0.0;
        return (double) intersection.size() / union.size();
    }
}

// Template Pattern: Abstract Document
abstract class Document
{
    protected String filename;
    protected String content;
    protected Map<String, Integer> frequencyMap;

    public Document(String filename)
    {
        this.filename = filename;
        this.frequencyMap = new HashMap<>();
    }

    public final void process() throws UnreadableFileException
    {
        loadContent();
        tokenizeAndMap();
    }

    protected abstract void loadContent() throws UnreadableFileException;

    protected void tokenizeAndMap()
    {
        String[] tokens = content.toLowerCase().split("\\W+");

        this.frequencyMap = Arrays.stream(tokens)
                .filter(word -> !word.isEmpty())
                .collect(Collectors.toMap(
                        word -> word,
                        word -> 1,
                        Integer::sum
                ));
    }

    public String getFilename() { return filename; }
    public Map<String, Integer> getFrequencyMap() { return frequencyMap; }
}

// Concrete Document
class TextFileDocument extends Document
{
    private File file;

    public TextFileDocument(File file)
    {
        super(file.getName());
        this.file = file;
    }

    @Override
    protected void loadContent() throws UnreadableFileException
    {
        try
        {
            this.content = new String(Files.readAllBytes(file.toPath()));
        }
        catch (IOException e)
        {
            throw new UnreadableFileException("Cannot read file: " + file.getName());
        }
    }
}

// Logic Core: Comparison Manager
class PlagiarismManager
{
    private List<Document> documents = new ArrayList<>();
    SimilarityMetric metric;

    public PlagiarismManager(SimilarityMetric metric)
    {
        this.metric = metric;
    }

    public void addDocument(Document doc)
    {
        try {
            doc.process();
            documents.add(doc);
            System.out.println("Loaded: " + doc.getFilename());
        }
        catch (UnreadableFileException e)
        {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void loadDirectory(String pathStr)
    {
        File folder = new File(pathStr);
        File[] listOfFiles = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (listOfFiles != null)
        {
            for (File file : listOfFiles)
            {
                addDocument(new TextFileDocument(file));
            }
        }
        else
        {
            System.out.println("No .txt files found or invalid directory.");
        }
    }

    static class ComparisonResult
    {
        String doc1, doc2;
        double score;

        public ComparisonResult(String d1, String d2, double s)
        {
            this.doc1 = d1; this.doc2 = d2; this.score = s;
        }
    }

    public List<ComparisonResult> compareAll()
    {
        List<ComparisonResult> results = new ArrayList<>();

        for (int i = 0; i < documents.size(); i++)
        {
            for (int j = i + 1; j < documents.size(); j++)
            {
                Document d1 = documents.get(i);
                Document d2 = documents.get(j);

                double score = metric.calculate(d1.getFrequencyMap(), d2.getFrequencyMap());
                results.add(new ComparisonResult(d1.getFilename(), d2.getFilename(), score));
            }
        }
        return results;
    }
}

// Main CLI Class
public class Main
{
    private static final Scanner scanner = new Scanner(System.in);
    private static PlagiarismManager manager = new PlagiarismManager(new CosineMetric());
    private static List<PlagiarismManager.ComparisonResult> lastResults = new ArrayList<>();

    public static void main(String[] args)
    {
        System.out.println("=== Plagiarism Checker (Vector Space Model) ===");

        while (true)
        {
            System.out.println("\n1. Add Directory");
            System.out.println("2. Compute Similarity");
            System.out.println("3. Export Report");
            System.out.println("4. Change Metric (Strategy)");
            System.out.println("5. Exit");
            System.out.print("Select option: ");

            String input = scanner.nextLine();

            switch (input)
            {
                case "1":
                    System.out.print("Enter directory path (e.g., ./submissions): ");
                    String path = scanner.nextLine();
                    manager.loadDirectory(path);
                    break;
                case "2":
                    performComparison();
                    break;
                case "3":
                    exportReports();
                    break;
                case "4":
                    toggleStrategy();
                    break;
                case "5":
                    System.out.println("Exiting.");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void performComparison()
    {
        System.out.println("Computing similarities using " + manager.metric.getName() + "...");
        lastResults = manager.compareAll();

        lastResults.sort((r1, r2) -> Double.compare(r2.score, r1.score));

        System.out.println("--- Top Matches ---");
        lastResults.stream().limit(5).forEach(r ->
                System.out.printf("%s <-> %s : %.2f%%\n", r.doc1, r.doc2, r.score * 100)
        );
    }

    private static void exportReports()
    {
        if (lastResults.isEmpty())
        {
            System.out.println("No results to export. Run computation first.");
            return;
        }

        try
        {
            try (PrintWriter writer = new PrintWriter("similarity_matrix.csv"))
            {
                writer.println("Document A,Document B,Similarity Score,Percentage");
                for (PlagiarismManager.ComparisonResult r : lastResults)
                {
                    writer.printf("%s,%s,%.4f,%.2f%%\n", r.doc1, r.doc2, r.score, r.score * 100);
                }
            }
            System.out.println("Exported: similarity_matrix.csv");

            try (PrintWriter writer = new PrintWriter("plagiarism_flags.txt"))
            {
                writer.println("POTENTIAL PLAGIARISM FLAGS (Threshold > 50%)");
                writer.println("---------------------------------------------");
                for (PlagiarismManager.ComparisonResult r : lastResults)
                {
                    if (r.score > 0.5)
                    {
                        writer.printf("[FLAGGED] %s and %s are %.2f%% similar.\n",
                                r.doc1, r.doc2, r.score * 100);
                    }
                }
            }
            System.out.println("Exported: plagiarism_flags.txt");

        }
        catch (IOException e)
        {
            System.err.println("Error writing files: " + e.getMessage());
        }
    }

    private static void toggleStrategy()
    {
        System.out.println("1. Cosine Similarity");
        System.out.println("2. Jaccard Index");
        String choice = scanner.nextLine();
        if (choice.equals("2"))
        {
            manager = new PlagiarismManager(new JaccardMetric());
            System.out.println("Switched to Jaccard Metric.");
        }
        else
        {
            manager = new PlagiarismManager(new CosineMetric());
            System.out.println("Switched to Cosine Metric.");
        }
        lastResults.clear();
    }
}