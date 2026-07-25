class One
{
    int i1 = 10;
    One()
    {
        System.out.println("it is a super class default constructor");
        System.out.println("super class variable value="+this.i1);
    }
    One(int i1)
    {
        this.i1=i1;
        System.out.println("super class variable="+this.i1);
    }
    void display()
    {
        System.out.println("super class variable value="+this.i1);
    }
}
class Two extends One
{
    int i2 = 100;
    Two()
    {
        super(200);
        System.out.println("it is a sub class default constructor");
        System.out.println("sub class variable="+this.i2);
        System.out.println("super variable:"+super.i1);
        super.display();
    }
    Two(int i2)
    {
        //access super class default constructor
        super(2000);
        this.i2=i2;
    }
    void display()
    {
        super.display();
    }
}
public class Main
{
    public static void main(String[] args)
    {
        Two t1=new Two();
        t1.display();
    }
}