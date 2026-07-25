CO4 - IMP QUESTION ANSWERS JAVA

03 December 2025
        20:11

// File: EmployeeSalaryOOP.java
        package co4.transition;

/** Convert a procedural program for calculating employee salary into an OOP design using classes and objects. */
public class EmployeeSalaryOOP {

    // OOP Design: Encapsulates employee data and salary calculation logic
    public static class Employee {
        private String name;
        private double baseSalary;
        private double hra;
        private double da;

        public Employee(String name, double baseSalary, double hra, double da) {
            this.name = name;
            this.baseSalary = baseSalary;
            this.hra = hra;
            this.da = da;
        }

        public double calculateGrossSalary() {
            return baseSalary + hra + da;
        }

        public void displaySalary() {
            System.out.println("Employee: " + name);
            System.out.printf("Base: %.2f, HRA: %.2f, DA: %.2f%n", baseSalary, hra, da);
            System.out.printf("Gross Salary: %.2f%n", calculateGrossSalary());
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Alice Johnson", 50000.0, 10000.0, 5000.0);
        emp.displaySalary();
    }
}


// File: MenuCalculatorOOP.java
package co4.transition;

/** Rewrite a procedural menu-driven calculator into an object-oriented version using separate classes for operations. */
public class MenuCalculatorOOP {

    // Interface (Abstraction) for all operations
    public interface Operation {
        double execute(double a, double b);
    }

    // Class for Addition
    public static class Addition implements Operation {
        @Override
        public double execute(double a, double b) { return a + b; }
    }

    // Class for Subtraction
    public static class Subtraction implements Operation {
        @Override
        public double execute(double a, double b) { return a - b; }
    }

    public static void main(String[] args) {
        double num1 = 15.0;
        double num2 = 7.0;

        // Use the interface reference to perform different operations (Polymorphism)
        Operation opAdd = new Addition();
        System.out.println("Addition (" + num1 + " + " + num2 + "): " + opAdd.execute(num1, num2));

        Operation opSub = new Subtraction();
        System.out.println("Subtraction (" + num1 + " - " + num2 + "): " + opSub.execute(num1, num2));
    }
}


// File: StudentRecordSystem.java
package co4.transition;
import java.io.File;
import java.io.IOException;

/** Apply OOP principles to convert a file-based student record system into a modular class-based design. */
public class StudentRecordSystem {

    public static class Student {
        private final int id;
        private final String name;
        private final String grade;

        public Student(int id, String name, String grade) {
            this.id = id;
            this.name = name;
            this.grade = grade;
        }

        public String toFileFormat() {
            return id + "," + name + "," + grade;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
        }
    }

    // Modular Class to handle file operations
    public static class StudentFileManager {
        private final String fileName = "student_records.txt";

        // Abstraction: User only calls save, the file details are encapsulated
        public void saveRecord(Student s) {
            try {
                // Simulate file writing in a real-world scenario
                File file = new File(fileName);
                java.nio.file.Files.write(file.toPath(), (s.toFileFormat() + "\n").getBytes(), java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.APPEND);
                System.out.println("Saved record for " + s.name + " to " + fileName);
            } catch (IOException e) {
                System.err.println("Error saving record: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Elara", "A");
        StudentFileManager manager = new StudentFileManager();
        manager.saveRecord(s1);
    }
}


// File: EncapsulatedGlobal.java
package co4.transition;

/** Replace global variables in a procedural program with proper encapsulated fields inside classes. */
public class EncapsulatedGlobal {

    // Encapsulation: Global configuration/constants moved to a dedicated class
    public static class SystemConfig {
        // Private fields ensure data integrity and prevent direct modification
        private static final double DEFAULT_TAX_RATE = 0.18;
        private static final String APP_VERSION = "1.0.2";

        // Public static methods provide controlled read access (like a getter)
        public static double getTaxRate() {
            return DEFAULT_TAX_RATE;
        }

        public static String getAppVersion() {
            return APP_VERSION;
        }
    }

    public static void main(String[] args) {
        double price = 250.0;
        // Access constants through the class's public static method
        double tax = price * SystemConfig.getTaxRate();
        System.out.printf("Application Version: %s%n", SystemConfig.getAppVersion());
        System.out.printf("Price: %.2f, Tax (%.0f%%): %.2f%n", price, SystemConfig.getTaxRate() * 100, tax);
        System.out.printf("Total: %.2f%n", price + tax);
    }
}


// File: LibraryManagement.java
package co4.transition;

/** Apply the concepts of abstraction and encapsulation to redesign a procedural program for library management. */
public class LibraryManagement {

    public static class Book {
        private final String title;
        private final String author;
        // Encapsulation: isIssued is an internal state, hidden from external access
        private boolean isIssued;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
            this.isIssued = false;
        }

        // Abstraction: Public methods provide simple actions that manage the complex internal state
        public void issueBook() {
            if (!isIssued) {
                isIssued = true;
                System.out.println("SUCCESS: " + title + " has been issued.");
            } else {
                System.out.println("FAIL: " + title + " is already issued.");
            }
        }

        public void returnBook() {
            if (isIssued) {
                isIssued = false;
                System.out.println("SUCCESS: " + title + " has been returned.");
            } else {
                System.out.println("FAIL: " + title + " was not checked out.");
            }
        }

        public boolean isIssued() {
            return isIssued;
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java OOP Fundamentals", "G. Gosling");
        System.out.println("Status: " + b1.title + " is issued? " + b1.isIssued());

        b1.issueBook();
        b1.issueBook(); // Attempt to issue again (internal state prevents it)

        b1.returnBook();
        System.out.println("Status: " + b1.title + " is issued? " + b1.isIssued());
    }
}


// File: BookClassDesign.java
package co4.classes;

/** Design a class Book with suitable attributes and methods, then create objects and display their details. */
public class BookClassDesign {

    public static class Book {
        // Attributes (Fields)
        String title;
        String author;
        int isbn;

        // Constructor
        public Book(String title, String author, int isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
        }

        // Method
        public void displayDetails() {
            System.out.println("--- Book Details ---");
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("ISBN: " + isbn);
        }
    }

    public static void main(String[] args) {
        // Create objects (instances)
        Book book1 = new Book("The Code Master", "A. Smith", 97812345);
        Book book2 = new Book("Data Structures 101", "B. Khan", 97867890);

        // Call method on objects
        book1.displayDetails();
        book2.displayDetails();
    }
}


// File: HighestMarks.java
package co4.classes;

/** Apply object creation logic to represent 5 students and print their highest marks. */
public class HighestMarks {

    public static class Student {
        String name;
        int marks;

        public Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {
        // Create 5 student objects
        Student[] students = {
                new Student("Stu A", 85),
                new Student("Stu B", 92),
                new Student("Stu C", 78),
                new Student("Stu D", 95), // Highest marks
                new Student("Stu E", 88)
        };

        int highestMarks = 0;
        String topStudent = "";

        for (Student s : students) {
            if (s.marks > highestMarks) {
                highestMarks = s.marks;
                topStudent = s.name;
            }
        }
        System.out.println("Highest Marks: " + highestMarks + " (Achieved by: " + topStudent + ")");
    }
}


// File: InventoryValue.java
package co4.classes;

/** Write a program that uses multiple objects of a Product class to compute total inventory value. */
public class InventoryValue {

    public static class Product {
        String name;
        int quantity;
        double price;

        public Product(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        // Method to calculate value for this specific product object
        public double getInventoryValue() {
            return quantity * price;
        }
    }

    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 10, 750.00);
        Product p2 = new Product("Keyboard", 50, 35.00);
        Product p3 = new Product("Monitor", 15, 200.00);

        double totalValue = p1.getInventoryValue() + p2.getInventoryValue() + p3.getInventoryValue();
        System.out.printf("Total Inventory Value: $%.2f%n", totalValue);
    }
}


// File: TemperatureConverter.java
package co4.classes;

/** Create an object-oriented solution for converting temperature (C <-> F) using methods. */
public class TemperatureConverter {

    public static class Converter {
        // Method for Celsius to Fahrenheit
        public double cToF(double celsius) {
            return (celsius * 9 / 5) + 32;
        }

        // Method for Fahrenheit to Celsius
        public double fToC(double fahrenheit) {
            return (fahrenheit - 32) * 5 / 9;
        }
    }

    public static void main(String[] args) {
        Converter conv = new Converter();
        double c = 25.0;
        double f = 77.0;

        System.out.printf("%.1f C is %.1f F%n", c, conv.cToF(c));
        System.out.printf("%.1f F is %.1f C%n", f, conv.fToC(f));
    }
}


// File: RectangleAreaPerimeter.java
package co4.classes;

/** Implement a Rectangle class and use objects to compute area and perimeter. */
public class RectangleAreaPerimeter {

    public static class Rectangle {
        double length;
        double width;

        public Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        public double getArea() {
            return length * width;
        }

        public double getPerimeter() {
            return 2 * (length + width);
        }
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5.0, 3.0);
        Rectangle r2 = new Rectangle(10.5, 6.0);

        System.out.println("Rectangle 1 (5x3):");
        System.out.printf("  Area: %.1f%n", r1.getArea());
        System.out.printf("  Perimeter: %.1f%n", r1.getPerimeter());

        System.out.println("Rectangle 2 (10.5x6):");
        System.out.printf("  Area: %.1f%n", r2.getArea());
        System.out.printf("  Perimeter: %.1f%n", r2.getPerimeter());
    }
}


// File: DiscountCalculator.java
package co4.methods;

/** Write a method calculateDiscount(price, percent) and apply it to multiple product objects. */
public class DiscountCalculator {

    public static class Product {
        String name;
        double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    // Static method: can be called without an object
    public static double calculateDiscount(double price, double percent) {
        return price * (percent / 100.0);
    }

    public static void main(String[] args) {
        Product p1 = new Product("Headphones", 1500.0);
        Product p2 = new Product("USB Drive", 500.0);
        double discountRate = 12.5;

        double discount1 = calculateDiscount(p1.price, discountRate);
        double finalPrice1 = p1.price - discount1;

        double discount2 = calculateDiscount(p2.price, discountRate);
        double finalPrice2 = p2.price - discount2;

        System.out.printf("%s (%.2f): Final price with %.1f%% discount: %.2f%n", p1.name, p1.price, discountRate, finalPrice1);
        System.out.printf("%s (%.2f): Final price with %.1f%% discount: %.2f%n", p2.name, p2.price, discountRate, finalPrice2);
    }
}


// File: VowelCounter.java
package co4.methods;

/** Create a method that takes a string and returns the number of vowels; use it through a class. */
public class VowelCounter {

    public static class StringUtility {
        public int countVowels(String text) {
            int count = 0;
            String lowerText = text.toLowerCase();
            for (int i = 0; i < lowerText.length(); i++) {
                char ch = lowerText.charAt(i);
                // Check for vowels
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count++;
                }
            }
            return count; // Returns the count (integer return type)
        }
    }

    public static void main(String[] args) {
        StringUtility util = new StringUtility();
        String phrase = "Programming is Fun";
        int vowels = util.countVowels(phrase);
        System.out.println("Vowels in '" + phrase + "': " + vowels);
    }
}


// File: GradeCalculator.java
package co4.methods;

/** Apply method logic to implement a grade calculator using marks passed as parameters. */
public class GradeCalculator {

    public static class GradingSystem {
        public String calculateGrade(int marks) { // Marks passed as parameter, String returned
            if (marks >= 90) return "A+";
            else if (marks >= 80) return "A";
            else if (marks >= 70) return "B";
            else if (marks >= 60) return "C";
            else return "F";
        }
    }

    public static void main(String[] args) {
        GradingSystem gs = new GradingSystem();
        int mark1 = 92;
        int mark2 = 65;

        System.out.println("Marks " + mark1 + " -> Grade: " + gs.calculateGrade(mark1));
        System.out.println("Marks " + mark2 + " -> Grade: " + gs.calculateGrade(mark2));
    }
}


// File: PrimeChecker.java
package co4.methods;

/** Implement a function to check whether a number is prime using class methods. */
public class PrimeChecker {

    public static class MathUtility {
        public boolean isPrime(int number) { // Returns boolean
            if (number <= 1) return false;
            for (int i = 2; i * i <= number; i++) {
                if (number % i == 0) return false;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        MathUtility util = new MathUtility();
        int n1 = 17;
        int n2 = 20;
        System.out.println(n1 + " is prime: " + util.isPrime(n1));
        System.out.println(n2 + " is prime: " + util.isPrime(n2));
    }
}


// File: LargestNumber.java
package co4.methods;

/** Write a method to return the largest of three numbers using object-oriented structure. */
public class LargestNumber {

    public static class NumberComparer {
        public int findLargest(int a, int b, int c) {
            // Uses built-in Math.max for conciseness
            return Math.max(a, Math.max(b, c));
        }
    }

    public static void main(String[] args) {
        NumberComparer nc = new NumberComparer();
        int n1 = 45;
        int n2 = 99;
        int n3 = 72;
        int largest = nc.findLargest(n1, n2, n3);
        System.out.println("Largest of (" + n1 + ", " + n2 + ", " + n3 + "): " + largest);
    }
}


// File: OverloadedAdder.java
package co4.overloading;

/** Create overloaded add() methods for int, float, and double, and apply them in a calculator class. */
public class OverloadedAdder {

    public static class Calculator {
        // 1. Add two integers
        public int add(int a, int b) {
            System.out.println("Adding two ints: " + (a + b));
            return a + b;
        }

        // 2. Add two floats
        public float add(float a, float b) {
            System.out.println("Adding two floats: " + (a + b));
            return a + b;
        }

        // 3. Add two doubles
        public double add(double a, double b) {
            System.out.println("Adding two doubles: " + (a + b));
            return a + b;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.add(10, 20);          // Calls int version
        calc.add(10.5f, 5.5f);     // Calls float version
        calc.add(100.1, 50.9);     // Calls double version
    }
}


// File: OverloadedArea.java
package co4.overloading;

/** Implement method overloading for area() methods for circle, rectangle, and triangle. */
public class OverloadedArea {

    public static class ShapeCalculator {
        // 1. Area of Circle (one parameter: radius)
        public double area(double radius) {
            System.out.print("Circle Area: ");
            return Math.PI * radius * radius;
        }

        // 2. Area of Rectangle (two parameters: length, width)
        public double area(int length, int width) {
            System.out.print("Rectangle Area: ");
            return length * width;
        }

        // 3. Area of Triangle (three parameters: base, height, flag)
        // Note: The boolean flag is necessary to differentiate the signature from the rectangle area if using doubles.
        public double area(double base, double height, boolean isTriangle) {
            System.out.print("Triangle Area: ");
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {
        ShapeCalculator sc = new ShapeCalculator();
        System.out.printf("%.2f%n", sc.area(5.0));                // Circle
        System.out.printf("%.1f%n", sc.area(4, 6));               // Rectangle
        System.out.printf("%.1f%n", sc.area(10.0, 5.0, true));    // Triangle
    }
}


// File: OverloadedDisplay.java
package co4.overloading;

/** Use method overloading to design a display() function that accepts int, String, and Student objects. */
public class OverloadedDisplay {

    public static class Student {
        String name;
        int rollNo;
        public Student(String name, int rollNo) { this.name = name; this.rollNo = rollNo; }
    }

    public static class Printer {
        // 1. Accepts int
        public void display(int data) {
            System.out.println("Displaying Integer: " + data);
        }

        // 2. Accepts String
        public void display(String data) {
            System.out.println("Displaying String: " + data);
        }

        // 3. Accepts Student object
        public void display(Student data) {
            System.out.println("Displaying Student Object: " + data.name + " (Roll: " + data.rollNo + ")");
        }
    }

    public static void main(String[] args) {
        Printer p = new Printer();
        p.display(42);
        p.display("Hello Overloading");
        p.display(new Student("Kavya", 22));
    }
}


// File: OverloadedValidator.java
package co4.overloading;

/** Apply overloading to validate user input in multiple formats (age as int, age as string). */
public class OverloadedValidator {

    public static class Validator {
        private final int MIN_AGE = 0;
        private final int MAX_AGE = 120;

        // 1. Validate age passed as an integer
        public boolean validateAge(int age) {
            System.out.print("Validating int age (" + age + "): ");
            return age > MIN_AGE && age <= MAX_AGE;
        }

        // 2. Validate age passed as a string
        public boolean validateAge(String ageStr) {
            System.out.print("Validating string age ('" + ageStr + "'): ");
            try {
                int age = Integer.parseInt(ageStr);
                // Delegate to the int version of the method
                return validateAge(age);
            } catch (NumberFormatException e) {
                return false; // Not a valid number
            }
        }
    }

    public static void main(String[] args) {
        Validator v = new Validator();
        System.out.println(v.validateAge(30));
        System.out.println(v.validateAge("-5"));
        System.out.println(v.validateAge("45"));
        System.out.println(v.validateAge("twenty"));
    }
}


// File: OverloadedConstructors.java
package co4.overloading;

/** Write overloaded constructors for a Student class and create objects using each form. */
public class OverloadedConstructors {

    public static class Student {
        String name;
        int rollNo;
        String major;

        // 1. Default Constructor (No parameters)
        public Student() {
            this.name = "Guest";
            this.rollNo = 0;
            this.major = "Undecided";
            System.out.println("Default student created.");
        }

        // 2. Constructor with two parameters (Name and Roll)
        public Student(String name, int rollNo) {
            this.name = name;
            this.rollNo = rollNo;
            this.major = "CS"; // Default major
            System.out.println("Student with Name/Roll created.");
        }

        // 3. Constructor with three parameters (Full details)
        public Student(String name, int rollNo, String major) {
            this.name = name;
            this.rollNo = rollNo;
            this.major = major;
            System.out.println("Full student created.");
        }

        public void displayDetails() {
            System.out.println("-> Name: " + name + ", Roll: " + rollNo + ", Major: " + major);
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Dev", 101);
        Student s3 = new Student("Anjali", 102, "Electronics");

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}


// File: CarConstructorThis.java
package co4.this_keyword;

/** Apply this keyword inside a constructor to initialize variables for a Car class. */
public class CarConstructorThis {

    public static class Car {
        String make;    // Instance variable
        String model;   // Instance variable
        int year;

        // Constructor parameters share the same names as the instance variables
        public Car(String make, String model, int year) {
            // 'this.make' refers to the instance variable, 'make' refers to the parameter
            this.make = make;
            this.model = model;
            this.year = year;
        }

        public void displayDetails() {
            System.out.println(year + " " + make + " " + model);
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car("Honda", "City", 2022);
        myCar.displayDetails();
    }
}



// File: ConstructorChaining.java
package co4.this_keyword;

/** Design a class that uses constructor chaining (this()) to reduce duplicate initialization code. */
public class ConstructorChaining {

    public static class Product {
        String id;
        String name;
        double price;

        // 1. Base Constructor: Full details
        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        // 2. Constructor: ID and Name only, price defaults to 0.0
        public Product(String id, String name) {
            // Chains to the Base Constructor
            this(id, name, 0.0);
        }

        // 3. Constructor: ID only, name and price default
        public Product(String id) {
            // Chains to the two-parameter constructor
            this(id, "Unnamed Product");
        }

        public void display() {
            System.out.printf("Product ID: %s, Name: %s, Price: %.2f%n", id, name, price);
        }
    }

    public static void main(String[] args) {
        Product p1 = new Product("A001", "Smartphone", 500.0);
        Product p2 = new Product("A002", "Cable");
        Product p3 = new Product("A003");

        p1.display();
        p2.display();
        p3.display();
    }
}



// File: ThisNameResolution.java
package co4.this_keyword;

/** Create a program where constructor parameters and instance variables share the same name; resolve using this. */
public class ThisNameResolution {

    public static class Account {
        String owner; // Instance variable
        double balance;

        public Account(String owner, double balance) { // Parameters
            // Resolution: 'this.owner' refers to the class field, 'owner' refers to the parameter
            this.owner = owner;
            this.balance = balance;
        }

        public void showDetails() {
            System.out.println("Owner: " + owner + ", Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        Account acc = new Account("Priya Sharma", 25000.50);
        acc.showDetails();
    }
}



// File: AccountConstructor.java
package co4.this_keyword;

/** Apply parameterized constructors in a banking Account class to set default balance. */
public class AccountConstructor {

    public static class BankAccount {
        String accountNumber;
        String holderName;
        double balance;

        // Parameterized constructor
        public BankAccount(String accountNumber, String holderName, double initialBalance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            // Sets the initial balance upon creation
            this.balance = initialBalance;
        }

        public void getStatus() {
            System.out.printf("Account %s (Holder: %s) Balance: %.2f%n", accountNumber, holderName, balance);
        }
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("SB1001", "Rajat", 1500.0); // Initial balance 1500
        BankAccount acc2 = new BankAccount("SB1002", "Neha", 500.0);   // Initial balance 500

        acc1.getStatus();
        acc2.getStatus();
    }
}



// File: ThisPassObject.java
package co4.this_keyword;

/** Use this to pass the current object to another method inside the class. */
public class ThisPassObject {

    // A helper class that processes a Reporter object
    public static class Processor {
        public static void processReport(Reporter reporter) {
            System.out.println("Processor: Received report from " + reporter.sourceName);
            reporter.status = "COMPLETED"; // Modify the original object's state
        }
    }

    public static class Reporter {
        String sourceName;
        String status;

        public Reporter(String name) {
            this.sourceName = name;
            this.status = "PENDING";
        }

        // Method that initiates processing
        public void generateAndProcess() {
            System.out.println(sourceName + ": Status is " + status);
            // Pass the current Reporter object ('this') to the Processor
            Processor.processReport(this);
            System.out.println(sourceName + ": New status is " + status);
        }
    }

    public static void main(String[] args) {
        Reporter report = new Reporter("Module A");
        report.generateAndProcess();
    }
}



// File: BankEncapsulation.java
package co4.encapsulation;

/** Apply encapsulation to hide bank balance using private fields and public getters/setters. */
public class BankEncapsulation {

    public static class Account {
        // Private field (Encapsulation: data hiding)
        private double balance;

        public Account(double initialBalance) {
            this.balance = initialBalance;
        }

        // Public getter (controlled read access)
        public double getBalance() {
            return balance;
        }

        // Public setter/mutator (controlled write access with potential logic)
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } else {
                System.out.println("Deposit failed: Amount must be positive.");
            }
        }
    }

    public static void main(String[] args) {
        Account acc = new Account(5000.0);
        // acc.balance = 1000000.0; // ERROR: Cannot access private field directly
        acc.deposit(1000.0);
        acc.deposit(-50.0); // Fails due to internal setter logic

        System.out.println("Current Balance: " + acc.getBalance());
    }
}



// File: SecurePerson.java
package co4.encapsulation;

/** Rewrite a class with public fields into a secure version using private attributes. */
public class SecurePerson {

    // Secure version using encapsulation
    public static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            setAge(age); // Use setter for initial validation
        }

        // Getter for name
        public String getName() { return name; }

        // Getter for age
        public int getAge() { return age; }

        // Setter for age (with validation/security)
        public void setAge(int age) {
            if (age >= 0 && age <= 120) {
                this.age = age;
            } else {
                System.out.println("SECURITY ALERT: Invalid age rejected (" + age + ").");
            }
        }
    }

    public static void main(String[] args) {
        Person p = new Person("Ravi", 25);
        p.setAge(30);
        p.setAge(150); // Will be rejected

        System.out.println(p.getName() + " is " + p.getAge() + " years old.");
    }
}




// File: AccessSpecifiersDemo.java
package co4.encapsulation;

/** Demonstrate the effect of private, protected, and public by accessing members from another class. */
public class AccessSpecifiersDemo {

    // Base Class
    public static class BaseClass {
        private int privateVar = 1;     // Accessible only within BaseClass
        protected int protectedVar = 2; // Accessible within package AND subclasses
        public int publicVar = 3;       // Accessible everywhere
    }

    // Subclass (in the same package)
    public static class SubClass extends BaseClass {
        public void testSubAccess() {
            System.out.println("--- SubClass Access ---");
            // System.out.println("Private: " + privateVar); // COMPILE ERROR: Cannot access private
            System.out.println("Protected: " + protectedVar); // OK: Accessible in subclass
            System.out.println("Public: " + publicVar);       // OK: Accessible everywhere
        }
    }

    // Non-subclass (in the same package)
    public static class OtherClass {
        public void testOtherAccess(BaseClass b) {
            System.out.println("--- OtherClass Access ---");
            // System.out.println("Private: " + b.privateVar); // COMPILE ERROR
            System.out.println("Protected: " + b.protectedVar); // OK: Accessible within the same package
            System.out.println("Public: " + b.publicVar);
        }
    }

    public static void main(String[] args) {
        BaseClass b = new BaseClass();
        new SubClass().testSubAccess();
        new OtherClass().testOtherAccess(b);
    }
}


// File: SalaryValidation.java
package co4.encapsulation;

/** Implement setter validation (salary cannot be negative) using encapsulation. */
public class SalaryValidation {

    public static class Employee {
        private double salary;

        public Employee(double initialSalary) {
            setSalary(initialSalary); // Use the setter for initial assignment and validation
        }

        // Getter
        public double getSalary() {
            return salary;
        }

        // Setter with validation logic
        public void setSalary(double newSalary) {
            if (newSalary >= 0) { // Validation check
                this.salary = newSalary;
                System.out.println("Salary updated to: " + newSalary);
            } else {
                System.out.println("VALIDATION FAILED: Salary must be non-negative. Update ignored.");
            }
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(50000.0);
        e1.setSalary(55000.0);
        e1.setSalary(-100.0); // Attempt to set negative salary (will fail)

        System.out.println("Final valid salary: " + e1.getSalary());
    }
}



// File: LoginEncapsulation.java
package co4.encapsulation;

/** Use encapsulation to hide internal logic in a Login class (username & password). */
public class LoginEncapsulation {

    public static class LoginService {
        private final String storedUsername = "admin";
        private final String storedPassword = "secure_pass"; // Hashed in a real app

        // Private method: Hides the actual credential checking logic (Internal Logic)
        private boolean checkCredentials(String user, String pass) {
            return storedUsername.equals(user) && storedPassword.equals(pass);
        }

        // Public method: Provides the abstraction layer (API) to the user
        public boolean authenticate(String user, String pass) {
            // Public method uses the hidden private logic
            if (checkCredentials(user, pass)) {
                System.out.println("Login successful.");
                return true;
            } else {
                System.out.println("Login failed: Invalid credentials.");
                return false;
            }
        }
    }

    public static void main(String[] args) {
        LoginService service = new LoginService();
        service.authenticate("admin", "secure_pass");
        service.authenticate("user1", "wrong_pass");
        // service.checkCredentials("admin", "secure_pass"); // COMPILE ERROR: Cannot call private method
    }
}



// File: StaticCounter.java
package co4.statics;

/** Create a static counter to track the number of Employee objects created. */
public class StaticCounter {

    public static class Employee {
        // Static field: Belongs to the class, shared by ALL objects
        private static int employeeCount = 0;
        private final int id;
        private final String name;

        public Employee(String name) {
            // Increment the shared counter every time an object is created
            employeeCount++;
            this.id = employeeCount;
            this.name = name;
        }

        // Static method: Used to access the static field
        public static int getTotalEmployees() {
            return employeeCount;
        }

        public void display() {
            System.out.println("Employee ID: " + id + ", Name: " + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("Start Count: " + Employee.getTotalEmployees()); // Access via class name

        Employee e1 = new Employee("Kiran");
        Employee e2 = new Employee("Swati");
        Employee e3 = new Employee("Arjun");

        e1.display();
        System.out.println("Total Employees Created: " + Employee.getTotalEmployees());
    }
}



// File: StaticMathUtility.java
package co4.statics;

/** Apply static method usage to create a utility class for math operations. */
public class StaticMathUtility {

    // Utility class: Designed to be used without creating objects
    public static class MathUtil {
        // Private constructor prevents instantiation
        private MathUtil() { }

        // Static methods: Perform action based only on parameters
        public static int square(int n) {
            return n * n;
        }

        public static double cube(double n) {
            return n * n * n;
        }
    }

    public static void main(String[] args) {
        // Call static methods directly on the class
        System.out.println("Square of 7: " + MathUtil.square(7));
        System.out.println("Cube of 3.5: " + MathUtil.cube(3.5));
    }
}



// File: StaticTaxRate.java
package co4.statics;

/** Redesign a class so that tax percentage is static and shared among all objects. */
public class StaticTaxRate {

    public static class Invoice {
        // Static field: Shared tax rate for all invoices
        private static double TAX_RATE = 0.08; // 8%

        private final double amount;

        public Invoice(double amount) {
            this.amount = amount;
        }

        // Static method to change the shared tax rate
        public static void setGlobalTaxRate(double rate) {
            TAX_RATE = rate;
            System.out.println("INFO: Global Tax Rate changed to " + (TAX_RATE * 100) + "%");
        }

        public double calculateTotal() {
            return amount * (1 + TAX_RATE);
        }
    }

    public static void main(String[] args) {
        Invoice i1 = new Invoice(100.0);
        System.out.printf("Invoice 1 Total (8%%): %.2f%n", i1.calculateTotal());

        // Change the tax rate globally
        Invoice.setGlobalTaxRate(0.12);

        Invoice i2 = new Invoice(100.0); // New invoice automatically uses the new rate
        System.out.printf("Invoice 2 Total (12%%): %.2f%n", i2.calculateTotal());
    }
}



// File: StaticBlockInit.java
package co4.statics;
import java.util.ArrayList;
import java.util.List;

/** Apply static blocks to initialize configuration settings before main runs. */
public class StaticBlockInit {

    public static class ConfigLoader {
        private static final List<String> APPROVED_HOSTS = new ArrayList<>();
        public static final String DEFAULT_DB_URL;

        // Static Block: Executes exactly once when the class is loaded into memory
        static {
            System.out.println("--- Static Block: Initializing System Configuration ---");
            // Initialization logic (simulating reading from a config file)
            APPROVED_HOSTS.add("localhost");
            APPROVED_HOSTS.add("production.server.com");

            DEFAULT_DB_URL = "jdbc:mysql://127.0.0.1:3306/appdb";

            System.out.println("--- Configuration Loaded ---");
        }

        public static boolean isHostApproved(String host) {
            return APPROVED_HOSTS.contains(host);
        }
    }

    public static void main(String[] args) {
        // The static block will have already run by the time this is called
        System.out.println("Database URL: " + ConfigLoader.DEFAULT_DB_URL);
        System.out.println("Is 'localhost' approved? " + ConfigLoader.isHostApproved("localhost"));
        System.out.println("Is 'test.server.com' approved? " + ConfigLoader.isHostApproved("test.server.com"));
    }
}



// File: StaticConstants.java
package co4.statics;

/** Use static variables to store global constants (PI, TAX_RATE) and apply them. */
public class StaticConstants {

    // Dedicated class for constants
    public static class GlobalConstants {
        // public static final: Makes them accessible everywhere and ensures their value cannot change
        public static final double PI = 3.14159;
        public static final double MAX_DISCOUNT_PERCENT = 20.0;
        public static final String APP_NAME = "GeoCalcPro";
    }

    public static void main(String[] args) {
        // Use PI for area calculation
        double radius = 5.0;
        double area = GlobalConstants.PI * radius * radius;
        System.out.printf("Area of circle: %.2f%n", area);

        // Use MAX_DISCOUNT_PERCENT
        double itemPrice = 50.0;
        double maxDiscount = itemPrice * (GlobalConstants.MAX_DISCOUNT_PERCENT / 100);
        System.out.printf("Max discount on item: %.2f%n", maxDiscount);
    }
}



// File: BankingApp.java
package co4.apps;

/** Develop a small banking application with deposit, withdraw, and balance check using OOP classes. */
public class BankingApp {

    public static class BankAccount {
        private double balance; // Encapsulated data

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.printf("DEPOSIT: %.2f. New Balance: %.2f%n", amount, balance);
            } else {
                System.out.println("Error: Deposit amount must be positive.");
            }
        }

        public boolean withdraw(double amount) {
            if (amount > 0 && balance >= amount) {
                balance -= amount;
                System.out.printf("WITHDRAW: %.2f. New Balance: %.2f%n", amount, balance);
                return true;
            } else {
                System.out.println("Error: Insufficient funds or invalid amount.");
                return false;
            }
        }

        public double checkBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount(1000.0);
        System.out.println("Initial Balance: " + myAccount.checkBalance());

        myAccount.deposit(500.0);
        myAccount.withdraw(200.0);
        myAccount.withdraw(2000.0); // Fails
        System.out.println("Final Balance: " + myAccount.checkBalance());
    }
}



// File: GradeProcessingSystem.java
package co4.apps;

/** Create a student grade processing system using separate classes for Student, Result, and Utilities. */
public class GradeProcessingSystem {

    public static class Student {
        public final int id;
        public final String name;
        public Student(int id, String name) { this.id = id; this.name = name; }
    }

    public static class Result {
        public final Student student;
        public final int marks;
        public Result(Student s, int m) { this.student = s; this.marks = m; }
    }

    public static class GradeUtility {
        public static String getGrade(int marks) {
            if (marks >= 80) return "A";
            else if (marks >= 60) return "B";
            else return "C";
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Deepa");
        Student s2 = new Student(2, "Vikas");

        Result r1 = new Result(s1, 85);
        Result r2 = new Result(s2, 55);

        System.out.println(r1.student.name + " got marks: " + r1.marks + ", Grade: " + GradeUtility.getGrade(r1.marks));
        System.out.println(r2.student.name + " got marks: " + r2.marks + ", Grade: " + GradeUtility.getGrade(r2.marks));
    }
}



// File: ElectricityBill.java
package co4.apps;

/** Apply OOP concepts to build a modular electricity bill calculator. */
public class ElectricityBill {

    public static class BillingSlab {
        private static final double RATE_SLAB1 = 5.0; // Rate per unit for first 100 units
        private static final double RATE_SLAB2 = 7.5; // Rate per unit for units above 100

        // Hides complex logic for calculating cost
        public static double calculateCost(int units) {
            double cost = 0;
            if (units <= 100) {
                cost = units * RATE_SLAB1;
            } else {
                cost = (100 * RATE_SLAB1) + ((units - 100) * RATE_SLAB2);
            }
            return cost;
        }
    }

    public static class CustomerMeter {
        private final String customerId;
        private final int unitsConsumed;
        public CustomerMeter(String id, int units) { this.customerId = id; this.unitsConsumed = units; }

        public double generateBill() {
            return BillingSlab.calculateCost(unitsConsumed);
        }

        public void printBill() {
            System.out.printf("Customer ID: %s, Units: %d, Bill Amount: %.2f%n",
                    customerId, unitsConsumed, generateBill());
        }
    }

    public static void main(String[] args) {
        CustomerMeter cm1 = new CustomerMeter("CUST101", 80);
        CustomerMeter cm2 = new CustomerMeter("CUST102", 150);

        cm1.printBill();
        cm2.printBill();
    }
}



// File: InvoiceSystem.java
package co4.apps;
import java.util.ArrayList;
import java.util.List;

/** Design an Invoice Billing System using Product and Invoice classes. */
public class InvoiceSystem {

    // Class for individual item details
    public static class Product {
        public final String name;
        public final double unitPrice;
        public Product(String name, double price) { this.name = name; this.unitPrice = price; }
    }

    // Invoice class aggregates Product objects
    public static class Invoice {
        private final String invoiceId;
        private final List<LineItem> items = new ArrayList<>();

        public Invoice(String id) { this.invoiceId = id; }

        // Inner class for quantity in the invoice
        private static class LineItem {
            Product product;
            int quantity;
            double getTotal() { return product.unitPrice * quantity; }
        }

        public void addItem(Product product, int quantity) {
            LineItem item = new LineItem();
            item.product = product;
            item.quantity = quantity;
            items.add(item);
        }

        public double calculateTotalBill() {
            double total = 0;
            for (LineItem item : items) {
                total += item.getTotal();
            }
            return total;
        }

        public void printInvoice() {
            System.out.println("--- Invoice " + invoiceId + " ---");
            items.forEach(item ->
                    System.out.printf("  %d x %s @ %.2f = %.2f%n",
                            item.quantity, item.product.name, item.product.unitPrice, item.getTotal())
            );
            System.out.printf("Total Payable: %.2f%n", calculateTotalBill());
        }
    }

    public static void main(String[] args) {
        Product pLaptop = new Product("Laptop X20", 80000.0);
        Product pMouse = new Product("Wireless Mouse", 1200.0);

        Invoice inv = new Invoice("INV-2023-001");
        inv.addItem(pLaptop, 1);
        inv.addItem(pMouse, 2);

        inv.printInvoice();
    }
}


// File: AttendanceSystem.java
package co4.apps;
import java.util.HashMap;
import java.util.Map;

/** Implement an Attendance System using multiple classes and aggregation. */
public class AttendanceSystem {

    public static class Student {
        public final int rollNo;
        public final String name;
        public Student(int r, String n) { this.rollNo = r; this.name = n; }
        @Override public String toString() { return name + " (" + rollNo + ")"; }
    }

    public static class Session {
        public final String topic;
        public Session(String t) { this.topic = t; }
    }

    // AttendanceRecord aggregates Student and Session data
    public static class AttendanceRecord {
        private final Session session;
        // Map aggregates attendance status for multiple students
        private final Map<Student, Boolean> attendanceMap = new HashMap<>();

        public AttendanceRecord(Session s) { this.session = s; }

        public void markAttendance(Student s, boolean present) {
            attendanceMap.put(s, present);
        }

        public void displayReport() {
            System.out.println("--- Attendance Report for: " + session.topic + " ---");
            attendanceMap.forEach((student, status) ->
                    System.out.println(student + " is " + (status ? "PRESENT" : "ABSENT"))
            );
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(10, "Rahul");
        Student s2 = new Student(11, "Meena");
        Session ss = new Session("OOP Concepts");

        AttendanceRecord record = new AttendanceRecord(ss);
        record.markAttendance(s1, true);
        record.markAttendance(s2, false);

        record.displayReport();
    }
}