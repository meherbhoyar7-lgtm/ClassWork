public class Main
{
    void display() {
        System.out.println("it is instance method 1");
    }

    static {
        System.out.println("it is static block 1");
    }


    void display2() {
        System.out.println("it is instance method 2");
    }

    static {
        System.out.println("it is static block 2");
    }

    static void display3() {
        System.out.println("it is static method 2");
    }
}
public static void Main(String[] args)
{
    System.out.println("it is a static method 1");
    StaticBlockDemo s1=new StaticBlockDemo();
    s1.display();
    s1.display2();
    StaticBlockDemo.display3();
}
}