class Sample1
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
}

public class Main
{
    public static void main(String[] args)
    {
          Sample1 s1=new Sample1();
          s1.sum();
          int result=s1.sub();
          System.out.println("Subtraction Result :"+result);
          int result1=s1.mul(5,6);
        System.out.println("Result of Multiplication="+result1);
    }
}