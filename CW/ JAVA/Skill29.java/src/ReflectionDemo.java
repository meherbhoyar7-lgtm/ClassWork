import java.lang.reflect.*;

class DemoClass {
    private int x;
    public String name;

    public DemoClass() { x=0; name=""; }
    public void show() { System.out.println("x="+x+", name="+name); }
}

public class ReflectionDemo {
    public static void main(String[] args) throws Exception {
        Class<?> cls = Class.forName("DemoClass");

        System.out.println("Class Name: "+cls.getName());

        System.out.println("Fields:");
        for (Field f : cls.getDeclaredFields()) System.out.println(f);

        System.out.println("Methods:");
        for (Method m : cls.getDeclaredMethods()) System.out.println(m);

        System.out.println("Constructors:");
        for (Constructor<?> c : cls.getConstructors()) System.out.println(c);
    }
}
