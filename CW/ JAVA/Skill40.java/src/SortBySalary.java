import java.util.*;

class Employee {
    String name; double salary;
    Employee(String name,double salary){ this.name=name; this.salary=salary; }
    public String toString(){ return name+"("+salary+")"; }
}

public class SortBySalary {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee("Alice",50000),
                new Employee("Bob",75000),
                new Employee("Charlie",60000)
        );

        list.sort((e1,e2)->Double.compare(e1.salary,e2.salary));

        System.out.println("Employees sorted by salary:");
        list.forEach(System.out::println);
    }
}
