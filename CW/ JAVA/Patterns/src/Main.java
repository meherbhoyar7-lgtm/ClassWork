import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a, b;
        String name;
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter a value:");
        a = s1.nextInt();
        System.out.println("Enter b value:");
        b = s1.nextInt();
        System.out.println("Enter your name:");

        s1.nextLine();
        System.out.println("First number is=" + a);
        System.out.println("Second number is=" + b);
        System.out.printf("Entered name is:"name);
        if(a<b)
            System.out.println(a+ "is smaller than"+ b);
        else
            System.out.println(b +"is smaller than" +a);
        if(a>0)
            System.out.println("a is positive");
        else if(a<0)
            System.out.println("a is negative");
        else
            System.out.println("a is zero");
        if(a==1)
            System.out.println("day is monday");
        else if(a==2)
            System.out.println("day is tuesday");
        else if(a==3)
            System.out.println("day is wednesday");
        else if(a==4)
            System.out.println("day ios thursday");
        else if(a==5)
            System.out.println("day is friday");
        else if(a==6)
            System.out.println("day is saturday");
        else if(a==7)
            System.out.println("day is sunday");
        else
            System.out.println("Invalid day");

    }
}





//new operator:
    //class Sample
//{
//int a=10;
//void display()
//{
// s out(a);
//}
//}
//creation of object
//class name object name =new
//sample si=new Sample();
//s1.display
//control statements:
// conditional , loop control , choice or optional ,
//Scanner, DataInput Stream, BufferedReader
//in java using