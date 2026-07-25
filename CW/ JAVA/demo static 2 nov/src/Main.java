class Sample2
{
    void sum()
    {
        int a =10 , b =20 , result;
        result= a+b;
        System.out.println("Result of addition="+result);
    }

    int sub()
    {
        int a =10, b=6,result;
        result=a-b;
        return result;
    }

    int mul(int x , int y)
    {
        int a,b,result;
        a=x;
        b=y;
        result=a*b;
        return result;
    }

    int div()
    {
        int a = 10 , b = 10 , result2 ;
        result2 = a/b ;
        return result2;
    }

}

public class Main
{
    public static void main(String[] args)
    {
        Sample2 s2=new Sample2();
        s2.sum();
        int result=s2.sub();
        System.out.println("Subtraction Result :"+result);
        int result1=s2.mul(5,6);
        System.out.println("Result of Multiplication="+result1);
        int result2=s2.div();
        System.out.println("division = "+result2);
    }
}

