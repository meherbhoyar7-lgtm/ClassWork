import java.util.*;

class Employee {
    int id;
    String name;
    double basic;

    Employee(int id, String name, double basic) {
        this.id = id;
        this.name = name;
        this.basic = basic;
    }

    double getSalary() {
        return basic + basic * 0.30; // 30% total allowances
    }

    void show() {
        System.out.println(id + "  " + name + "  Salary: " + getSalary());
    }
}

public class PayrollShort {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add  2. Display  3. Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Basic Salary: ");
                    double basic = sc.nextDouble();

                    list.add(new Employee(id, name, basic));
                    break;

                case 2:
                    for (Employee e : list) e.show();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
