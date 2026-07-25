import java.io.*;

public class CSVColumnSum {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("data.csv"));
        String line;
        double sum = 0;

        System.out.print("Enter column index to sum (0-based): ");
        int col = new java.util.Scanner(System.in).nextInt();

        while ((line = br.readLine()) != null) {
            String[] arr = line.split(",");
            try {
                sum += Double.parseDouble(arr[col].trim());
            } catch (Exception e) { }
        }
        br.close();
        System.out.println("Sum of column "+col+" = "+sum);
    }
}
