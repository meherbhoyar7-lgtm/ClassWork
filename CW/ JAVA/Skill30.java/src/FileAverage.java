import java.io.*;
import java.util.*;

public class FileAverage {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("numbers.txt"));
        String line;
        int sum = 0, count = 0;

        while ((line = br.readLine()) != null) {
            try {
                sum += Integer.parseInt(line.trim());
                count++;
            } catch (NumberFormatException e) { }
        }
        br.close();

        if (count > 0)
            System.out.println("Average = " + (sum / (double)count));
        else
            System.out.println("No numeric data found.");
    }
}
