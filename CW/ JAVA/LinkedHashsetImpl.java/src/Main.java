import java.util.LinkedHashSet;

public class Main
{
    public static void main(String[] args)
    {
        LinkedHashSet<String> lh = new LinkedHashSet<>();
        System.out.println("Actors Names are : ");
        lh.add("Ananya");
        lh.add("Disha");
        lh.add("Samantha");
        lh.add("null");
        lh.add("Kiara");
        lh.add("Dua Lipa");
        lh.add("Sabrina Carpenter");
        lh.remove("Sabrina Carpenter");

        for (String i : lh)
        {
            System.out.println(i);
        }
        System.out.println(lh.contains("Sabrina Carpenter"));
        System.out.println("Size of object: " + lh.size());
    }
}
