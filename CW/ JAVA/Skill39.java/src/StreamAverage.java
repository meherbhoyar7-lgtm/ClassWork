import java.util.*;
import java.util.stream.*;

class Student2 {
    String name; double marks;
    Student2(String name,double marks){ this.name=name; this.marks=marks; }
    public String toString(){ return name+"("+marks+")"; }
}

public class StreamAverage {
    public static void main(String[] args) {
        List<Student2> list = Arrays.asList(
                new Student2("Alice",85),
                new Student2("Bob",72),
                new Student2("Charlie",90),
                new Student2("David",60)
        );

        double avg = list.stream().mapToDouble(s->s.marks).average().orElse(0);
        System.out.println("Average Marks: "+avg);

        System.out.println("Top Performers:");
        list.stream().filter(s->s.marks>avg).forEach(System.out::println);
    }
}
