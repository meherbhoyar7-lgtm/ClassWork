import java.util.HashMap;
import java.util.Map;

public class Main
{
    public static void main(String[] args)
    {
        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();
        hm.put(1, 50);
        hm.put(2, 500);
        hm.put(8, 505);
        hm.put(9, 600);
        hm.put(7, 70);
        hm.put(4, 50);
        System.out.println("Map Elements are :"+hm);
        System.out.println("Get keys from map object :"+hm.keySet());
        System.out.println("Get values from Map object :"+hm.values());
        //Retrieve elements from Map Objects
        System.out.println("Hash Map elements are:");
        for(Map.Entry<Integer, Integer>m:hm.entrySet())
        {
            System.out.println(m.getKey()+"\t"+m.getValue());
        }
    }
}