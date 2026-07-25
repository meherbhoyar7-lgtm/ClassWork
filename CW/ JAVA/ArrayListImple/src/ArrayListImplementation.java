package com.collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListImplementation {

    public static void main(String[] args)  throws Exception
    {
        ArrayList<Double> a1=new ArrayList<Double>();
        System.out.println("Employee salaries are:");
        a1.add(10.56);
        a1.addFirst(20.32);
        a1.addLast(20.32);
        a1.add(200.43);
        a1.add(null);
        a1.add(105.56);
        a1.add(null);
        System.out.println(a1.contains(10.56));
        Iterator<Double> d=a1.iterator();
        System.out.println();
        while(d.hasNext())
        {
            System.out.println(d.next());
        }
        System.out.println("Element available are:"+"\t"+a1.indexOf(10.56));
        System.out.println("Element available are:"+"\t"+a1.lastIndexOf(10.56));
        a1.removeFirst();
        a1.removeLast();
        a1.remove(2);
        System.out.println("Size of an object:"+a1.size());
        a1.set(3, 7.89);
        System.out.println("Get Element at :"+a1.get(2));
        System.out.println("Get object element:"+a1.get(3));
        System.out.println("Get object element:"+a1.getFirst());
        System.out.println("Object Elements after aremove operation: ");



    }

}