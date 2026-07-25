import java.util.*;

public class StudentMgmt {
    static List<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.print("\n1.Add 2.List 3.Update 4.Del 5.Exit? ");
            int ch = sc.nextInt(); sc.nextLine();
            if(ch==5) break;
            switch(ch) {
                case 1: add(); break;
                case 2: list(); break;
                case 3: update(); break;
                case 4: del(); break;
            }
        }
    }

    static void add() {
        System.out.print("ID:Name:Grade? ");
        students.add(new Student(sc.nextInt(), sc.next(), sc.nextDouble()));
    }

    static void list() {
        students.forEach(s -> System.out.println(s));
    }

    static void update() {
        System.out.print("ID? "); int id=sc.nextInt(); sc.nextLine();
        students.stream().filter(s->s.id==id).findFirst().ifPresent(s->{
            System.out.print("Name:Grade? "); s.name=sc.nextLine(); s.grade=sc.nextDouble();
        });
    }

    static void del() {
        System.out.print("ID? "); students.removeIf(s->s.id==sc.nextInt());
    }

    static class Student {
        int id; String name; double grade;
        Student(int id, String name, double grade) {this.id=id; this.name=name; this.grade=grade;}
        public String toString() {return id+":"+name+":"+grade;}
    }
}
