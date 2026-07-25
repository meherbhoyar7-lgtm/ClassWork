class Calculate
{
    void calculate(int x)
    {
        System.out.println("square of x="+(x*x));
    }
}

class calculate2 extends Calculate
{
    void calculate(int x)
    {
        System.out.println("Square root of x="+Math.sqrt(x));
    }
}

public class Main
{
    public static void main(String[] args)
    {
        calculate2 obj1=new calculate2();
            obj1.calculate(25);
    }
}