package KrishnaSIR;
import java.util.Scanner;

public class SumOfDigitsOfNumber
{
    public static int SumOfDigitsOfNumber ( int n )
    {
        int sum = 0 ;
        while ( n > 0 )
        {
            int digit = n % 10 ;
            sum = sum + digit ;
            n = n / 10 ;
        }
        return sum ;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a positive integer :");
        int n  = sc.nextInt();
        int result = SumOfDigitsOfNumber(n);
        System.out.println("Result :"+result);
        sc.close();
    }
}
