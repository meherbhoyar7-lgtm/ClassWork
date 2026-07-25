import java.io.*;
import java.util.*;

class Employee {
    String name;
    double salary;
    Employee(String name, double salary){ this.name=name; this.salary=salary; }
}

public class EmployeeReport {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        List<Employee> list = new ArrayList<>();

        System.out.print("Number of employees: ");
        int n = sc.nextInt(); sc.nextLine();

        for (int i=0;i<n;i++){
            System.out.print("Name: "); String name=sc.nextLine();
            System.out.print("Salary: "); double sal=sc.nextDouble(); sc.nextLine();
            list.add(new Employee(name,sal));
        }

        PrintWriter pw = new PrintWriter(new FileWriter("salary_report.txt"));
        pw.println("Name\tSalary\tTax\tNet Salary");

        for(Employee e : list){
            double tax = e.salary*0.1; // 10% tax
            pw.println(e.name+"\t"+e.salary+"\t"+tax+"\t"+(e.salary-tax));
        }
        pw.close();
        System.out.println("Report written to salary_report.txt");
    }
}
