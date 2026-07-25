import java.util.*;

class Student {
    int id;
    String name;
    HashMap<String, Integer> courseMarks = new HashMap<>();

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Add marks for a course
    void addMarks(String course, int marks) {
        courseMarks.put(course, marks);
    }

    // Compute CGPA (simple formula: marks/10 averaged)
    double getCGPA() {
        double total = 0;
        for (int m : courseMarks.values())
            total += (m / 10.0); // GPA of each subject

        return total / courseMarks.size();
    }

    void showResult() {
        System.out.println("\nID: " + id + "   Name: " + name);
        System.out.println("Marks:");
        for (String c : courseMarks.keySet())
            System.out.println("  " + c + " : " + courseMarks.get(c));

        System.out.println("CGPA: " + String.format("%.2f", getCGPA()));
    }
}

public class ResultProcessingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Student> records = new HashMap<>();

        while (true) {
            System.out.println("\n1.Add/Update Marks  2.View Result  3.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    // If student exists, reuse object
                    records.putIfAbsent(id, new Student(id, name));
                    Student st = records.get(id);

                    System.out.print("Course Name: ");
                    String course = sc.nextLine();

                    System.out.print("Marks (0–100): ");
                    int marks = sc.nextInt();

                    st.addMarks(course, marks);
                    System.out.println("Marks Added/Updated!");
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();

                    if (records.containsKey(sid))
                        records.get(sid).showResult();
                    else
                        System.out.println("Student Not Found!");
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
