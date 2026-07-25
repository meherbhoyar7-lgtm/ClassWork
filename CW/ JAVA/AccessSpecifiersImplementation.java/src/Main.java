class AccessSpecifiers
{
    private int a = 10 ;
    public int b = 20 ;
    protected int c = 30 ;
    int d = 40 ;
}

public class Main
{
    public static void main(String[] args)
    {
        AccessSpecifiers a1 = new AccessSpecifiers() ;
        System.out.println(a1.b) ;
        System.out.println(a1.c) ;
        System.out.println(a1.d) ;
    }
}
