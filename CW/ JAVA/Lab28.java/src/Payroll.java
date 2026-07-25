// Interface for incentive calculation
interface IncentivePolicy {
    double getIncentive(double basicSalary);
}

// Simple incentive policy
class SimpleIncentivePolicy implements IncentivePolicy {
    public double getIncentive(double basicSalary) {
        return basicSalary * 0.10; // 10% incentive
    }
}

// Employee class
class Employee {
    String name;
    double basicSalary;
    IncentivePolicy policy;

    Employee(String name, double basicSalary, IncentivePolicy policy) {
        this.name = name;
        this.basicSalary = basicSalary;
        this.policy = policy;
    }

    double getTotalSalary() {
        return basicSalary + policy.getIncentive(basicSalary);
    }

    void display() {
        System.out.println("Name        : " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Incentive   : " + policy.getIncentive(basicSalary));
        System.out.println("Total Salary: " + getTotalSalary());
        System.out.println("-----------------------------");
    }
}

// Main class
public class Payroll {
    public static void main(String[] args) {
        IncentivePolicy policy = new SimpleIncentivePolicy();

        Employee e1 = new Employee("Meher", 30000, policy);
        e1.display();

        Employee e2 = new Employee("Aarav", 25000, policy);
        e2.display();
    }
}
