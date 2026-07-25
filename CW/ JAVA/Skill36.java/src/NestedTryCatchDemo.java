import java.io.*;
import java.util.*;

public class NestedTryCatchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter file name to read: ");
            String fname = sc.nextLine();

            try (BufferedReader br = new BufferedReader(new FileReader(fname))) {
                System.out.println("First line: " + br.readLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        } catch (IOException e) {
            System.out.println("I/O Error!");
        }

        // User input validation
        int num = 0;
        boolean valid = false;
        while(!valid){
            try{
                System.out.print("Enter an integer: ");
                num = Integer.parseInt(sc.nextLine());
                valid = true;
            }catch(NumberFormatException e){
                System.out.println("Invalid input. Try again.");
            }
        }
        System.out.println("You entered: "+num);
    }
}
