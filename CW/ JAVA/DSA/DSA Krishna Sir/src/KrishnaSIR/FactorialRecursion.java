package KrishnaSIR;
import java.util.Scanner;

public class FactorialRecursion
{
    public static long factorial ( int N )
    {
        if ( N == 0 || N == 1)
        {
            return 1 ;
        }
        return N * factorial ( N - 1 );
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("Enter The Positive Number N :");
        int N = sc.nextInt();
        long result = factorial(N);
        System.out.println(+result);
        sc.close();
    }
}
