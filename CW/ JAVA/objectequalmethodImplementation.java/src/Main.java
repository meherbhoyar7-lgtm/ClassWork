class Emp5
{
    void display()
    {
        System.out.println("Object Equals method");
    }
}
public class Main
{
    public static void main(String[] args)
    {
        Emp5 e1=new Emp5() ;
        Emp5 e2=new Emp5() ;
        Integer i1=new Integer(10) ;
        Integer i2=new Integer(10) ;
        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
        if(e1.equals(e2))
        {
            System.out.println("Two objects are equal");
        }
        else
        {
            System.out.println("Two objects are not equal");
        }
        if(i1.equals(i2))
        {
            System.out.println("Two objects are equal");
        }
        else
        {
            System.out.println("Two objects are not equal");
        }
    }
}