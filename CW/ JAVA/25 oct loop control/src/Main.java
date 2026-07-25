import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        int i;
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter i value");
        i = s1.nextInt();
        //while loop
        while(i<10){
            System.out.println("Virat18");
            i++;//i=i+1
        }
        //do while loop
        do {
            System.out.println("Virat18");
            i++;//i=i+1
        } while(i<10);
        System.out.println("end of loop");
    }

}
