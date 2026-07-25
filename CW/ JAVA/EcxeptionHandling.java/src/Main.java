public class Main
{
    public static void main(String[] args)
    {
        int a = 10 , b ;
        System.out.println("Open file") ;
        System.out.println("a = " +a) ;
        try
        {
            //Exception occurred - ArithmeticException
            //exception occurred
            b = a / 2 ;
            System.out.println("b = " +b);
            //Exception occurred - ArrayIndexOutOfBoundsException
            int s[] = new int[] {10,20,30};
            s[5] = 100 ;
            System.out.println(s[5]);
        }
        catch (ArithmeticException ae)
        {
            System.out.println(ae) ;
            System.out.println("divide number by zero is invalid");
        }
        catch (ArrayIndexOutOfBoundsException aie)
        {
            System.out.println(aie);
            System.out.println("Accessing elements out of index is invalid");
        }
        finally
        {
            System.out.println("Close File") ;
        }
    }
}