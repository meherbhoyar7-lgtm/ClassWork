import java.sql.SQLOutput;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        int a[]={10,20,30,40,50};
        int n ;
        //array elements without loops
        System.out.println("Array Elements are :");
        System.out.println(a[0]);
        System.out.println(a[1]);
        System.out.println(a[2]);
        System.out.println(a[3]);
        System.out.println(a[4]);
        System.out.println("Array Elements with loops");

        for(int i=0;i<a.length;i++)
        {
        System.out.println(a[i]);
        }
        System.out.println("end of loop");


        //array creation using new operator
        int[] b=new int[]{100,200,300,400,500};
        //access array elements using loop
        for(int i=0;i<b.length;i++)
        {
            System.out.println(b[i]);
        }

        //another way for creating array using new operator
        int c[]=new int[5];
        c[0]=5;
        c[1]=15;
        System.out.println("array elements with default value:");
        for(int i=0;i<c.length;i++)
        {
            System.out.println(c[i]);
        }


        //accessing of array elements using for each loop
        System.out.println("accessing of array elements using for each loop");
        for(int x:a)
        {
            System.out.println("x");
        }



        //read an array elements from kb
        System.out.println("Enter size of an array :");
        Scanner s1=new Scanner(System.in);
        n=s1.nextInt();
        System.out.println("Enter Array elements are :");
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter"+ "\t"+(i+1)+ "element:");
            a[i] = s1.nextInt();
        }
        System.out.println("Array elements are :");
        for(int i=0;i<n;i++)
        {
            System.out.println(a[i]);
        }
        System.out.println("end of loop");

    }
}
