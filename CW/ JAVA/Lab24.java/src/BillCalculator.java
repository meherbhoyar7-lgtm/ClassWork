import java.util.Scanner;

class ElectricityBill {
    private int units;
    private double rate;

    public ElectricityBill(int units) {
        this.units = units;
        calculateRate();
    }

    private void calculateRate() {
        if (units <= 100) rate = 0.5;
        else if (units <= 200) rate = 0.7;
        else rate = 1.0;
    }

    public double calculateBill() {
        double base = units * rate;
        double tax = base * 0.10;
        return base + tax + 50; // Fixed charge
    }

    public String toString() {
        return String.format("Units: %d, Bill: $%.2f", units, calculateBill());
    }
}

// Usage
public class BillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units: ");
        int units = sc.nextInt();
        ElectricityBill bill = new ElectricityBill(units);
        System.out.println(bill);
    }
}
