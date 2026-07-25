import java.util.*;

class Vehicle {
    String name;
    double speed;    // km/h
    double mileage;  // km/l
    double fuelPrice; // per liter

    Vehicle(String name, double speed, double mileage, double fuelPrice) {
        this.name = name;
        this.speed = speed;
        this.mileage = mileage;
        this.fuelPrice = fuelPrice;
    }

    double travelTime(double distance) {
        return distance / speed; // hours
    }

    double travelCost(double distance) {
        return (distance / mileage) * fuelPrice;
    }

    void display(double distance) {
        System.out.println(name + ": Time = " + travelTime(distance) + "h, Cost = ₹" + travelCost(distance));
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehicle car = new Vehicle("Car", 60, 15, 100);
        Vehicle bike = new Vehicle("Bike", 40, 40, 100);

        System.out.print("Enter travel distance (km): ");
        double d = sc.nextDouble();

        car.display(d);
        bike.display(d);
    }
}
