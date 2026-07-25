import java.util.Vector;

public class VectorImplementation {

    public static void main(String[] args)
    {
        Vector<String> v1=new Vector<String>();
        v1.add("Ramu");
        v1.addFirst("Balu");
        v1.add("anu");
        v1.add(2,"mahi");
        v1.add(null);
        v1.add(1,"Raju");
        v1.add(null);
        System.out.println("Object Elements are :"+v1);
        v1.set(2, "balaya");
        System.out.println("Object Elements are :"+v1);
        System.out.println("Get Element :"+v1.get(2));
        v1.remove(2);
        System.out.println("Remove the element:"+v1);
    }

}