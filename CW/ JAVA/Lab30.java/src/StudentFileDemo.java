import java.io.*;

public class StudentFileDemo {

    public static void main(String[] args) {

        String fileName = "students.txt";

        // -------- WRITE TO FILE --------
        try {
            FileWriter fw = new FileWriter(fileName);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("101, Meher, 89\n");
            bw.write("102, Aarav, 76\n");
            bw.write("103, Sara, 92\n");

            bw.close();
            fw.close();

            System.out.println("Student records written to file.\n");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        // -------- READ FROM FILE --------
        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("Reading Student Records:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
