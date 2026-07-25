import java.util.Scanner;

public class Main
{
    static long factorial(long n)
    {
        if(n==0)
            return 1;
        else
            return n*factorial(n-1);
    }

    public static void main(String[] args)
    {
        Scanner s1=new Scanner(System.in);
        System.out.println("Enter number to which we want to find Factorial:");
        long n=s1.nextLong();
        long result=factorial(n);
        System.out.println("Factorial of"+n+"is:"+result);
    }
}

.