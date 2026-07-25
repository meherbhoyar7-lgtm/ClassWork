import java.util.*;
import java.util.stream.*;

public class WordFrequency {
    public static void main(String[] args) {
        String text = "apple banana apple orange banana apple";

        Map<String, Long> freq = Arrays.stream(text.split(" "))
                .collect(Collectors.groupingBy(w->w, LinkedHashMap::new, Collectors.counting()));

        System.out.println("Word Frequencies:");
        freq.forEach((k,v)->System.out.println(k+" : "+v));
    }
}
