public class Main
{
    public static void main(String[] args)
    {
        int a = 10;
        double b = 20.56;
        //double to int
        //by the user
        //typecast operator is required -- explicit or external type conversion
        a = (int) b;
        //int converted to double,smaller to bigger done by java compiler-implicit or internal type casting
        b = a;
        System.out.println(a);
        System.out.println(b);
    }
}