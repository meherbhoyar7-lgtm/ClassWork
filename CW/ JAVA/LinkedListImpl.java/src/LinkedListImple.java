import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListImple {
    public static void main(String[] args) {
        LinkedList<String> fr = new LinkedList<String>();
        fr.add("banana");
        fr.add("apple");
        fr.add(null);
        fr.add("orange");
        fr.add("grapes");
        fr.add("mango");
        fr.addFirst("sapota");
        fr.addLast("Grapes");
        fr.removeFirst();
        fr.removeLast();
        System.out.println("Get first Element:"+fr.getFirst());
        System.out.println("Get last element:"+fr.getLast());

        System.out.println("Fruit names are:");
        // forward iteration
        Iterator<String> i1 = fr.iterator();
        while (i1.hasNext()) {
            System.out.println(i1.next());
        }

        System.out.println("Object elements from last element to first element:");
        ListIterator<String> i2 = fr.listIterator(fr.size()); // start at end
        while (i2.hasPrevious()) {
            System.out.println(i2.previous());
        }
    }
}