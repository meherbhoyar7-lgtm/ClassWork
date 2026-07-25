import java.util.*;

class Student {
    String name; char grade;
    Student(String name, char grade){ this.name=name; this.grade=grade; }
    public String toString(){ return name; }
}

public class GroupByGrade {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice",'A'),
                new Student("Bob",'B'),
                new Student("Charlie",'A'),
                new Student("David",'C')
        );

        Map<Character, List<Student>> map = new HashMap<>();
        for (Student s : students)
            map.computeIfAbsent(s.grade, k->new ArrayList<>()).add(s);

        System.out.println("Students grouped by grade:");
        System.out.println(map);
    }
}
