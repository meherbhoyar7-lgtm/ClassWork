import java.io.*;

// Student class must implement Serializable
class Student implements Serializable {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID    : " + id);
        System.out.println("Name  : " + name);
        System.out.println("Marks : " + marks);
    }
}

public class SerializationDemo {
    public static void main(String[] args) {

        String fileName = "student.ser";

        // ----- SERIALIZATION -----
        try {
            Student s1 = new Student(101, "Meher", 89.5);

            FileOutputStream fos = new FileOutputStream(fileName);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s1);
            oos.close();
            fos.close();

            System.out.println("Student object serialized.\n");

        } catch (IOException e) {
            System.out.println("Serialization Error: " + e.getMessage());
        }

        // ----- DESERIALIZATION -----
        try {
            FileInputStream fis = new FileInputStream(fileName);
            ObjectInputStream ois = new ObjectInputStream(fis);

            Student s2 = (Student) ois.readObject();
            ois.close();
            fis.close();

            System.out.println("Student object deserialized:");
            s2.display();

        } catch (Exception e) {
            System.out.println("Deserialization Error: " + e.getMessage());
        }
    }
}
