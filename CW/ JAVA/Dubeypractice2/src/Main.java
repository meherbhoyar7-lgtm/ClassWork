CO5 - IMP QUESTION ANSWER JAVA

03 December 2025
        20:23

// File: SingleInheritance.java
        package co5.inheritance;

/** Single inheritance: Child class uses a method/field from the Parent class. */
public class SingleInheritance {

    public static class Parent {
        protected int value;

        public Parent(int value) {
            this.value = value;
        }

        // Method used by the child
        public int getValue() {
            return value;
        }
    }

    // Child inherits from Parent (Single Inheritance)
    public static class Child extends Parent {
        public Child(int value) {
            super(value);
        }

        public int calculateSquare() {
            // Child calls the Parent's method: getValue()
            return getValue() * getValue();
        }
    }

    public static void main(String[] args) {
        Child c = new Child(8);
        System.out.println("The number is: " + c.getValue());
        System.out.println("Square is: " + c.calculateSquare());
    }
}



// File: MultiLevelInheritance.java
package co5.inheritance;

/** Multilevel inheritance: A inherits B, B inherits C. */
public class MultiLevelInheritance {

    // Level 1: Base Class
    public static class Person {
        String name;
        public Person(String name) { this.name = name; }
        public void displayInfo() { System.out.print("Name: " + name); }
    }

    // Level 2: Student inherits Person
    public static class Student extends Person {
        int rollNo;
        public Student(String name, int rollNo) {
            super(name);
            this.rollNo = rollNo;
        }
        public void displayInfo() {
            super.displayInfo(); // Call parent method
            System.out.print(", Roll: " + rollNo);
        }
    }

    // Level 3: GraduateStudent inherits Student
    public static class GraduateStudent extends Student {
        String specialization;
        public GraduateStudent(String name, int rollNo, String spec) {
            super(name, rollNo);
            this.specialization = spec;
        }
        public void displayInfo() {
            super.displayInfo(); // Call parent (Student) method
            System.out.println(", Specialization: " + specialization);
        }
    }

    public static void main(String[] args) {
        GraduateStudent gs = new GraduateStudent("Aisha", 55, "Data Science");
        gs.displayInfo();
    }
}




// File: MarksInheritance.java
package co5.inheritance;

/** Inheritance-based OOP design for student marks. */
public class MarksInheritance {

    // Base class for common student data
    public static class Student {
        String name;
        int rollNo;
        public Student(String name, int rollNo) { this.name = name; this.rollNo = rollNo; }
        public void printHeader() { System.out.print(name + " (Roll " + rollNo + "): "); }
    }

    // Class for core marks (inherits common data)
    public static class CoreMarks extends Student {
        int mathMarks;
        int physicsMarks;
        public CoreMarks(String name, int rollNo, int math, int physics) {
            super(name, rollNo);
            this.mathMarks = math;
            this.physicsMarks = physics;
        }
        public int getTotalCore() { return mathMarks + physicsMarks; }
    }

    // Class for extra marks (inherits CoreMarks)
    public static class TotalMarks extends CoreMarks {
        int projectMarks;
        public TotalMarks(String name, int rollNo, int math, int physics, int project) {
            super(name, rollNo, math, physics);
            this.projectMarks = project;
        }
        public int getTotalGrand() { return getTotalCore() + projectMarks; }

        public void printResult() {
            printHeader();
            System.out.println("Math: " + mathMarks + ", Physics: " + physicsMarks +
                    ", Project: " + projectMarks + ", Grand Total: " + getTotalGrand());
        }
    }

    public static void main(String[] args) {
        TotalMarks student1 = new TotalMarks("Gautam", 12, 90, 85, 10);
        student1.printResult();
    }
}




// File: HierarchicalInheritance.java
package co5.inheritance;

/** Hierarchical inheritance: One base class, multiple derived classes. */
public class HierarchicalInheritance {

    // Base Class
    public static class Employee {
        String name;
        double baseSalary = 50000.0;
        public Employee(String name) { this.name = name; }
        public double calculateSalary() { return baseSalary; } // Base calculation
    }

    // Derived Class 1
    public static class Manager extends Employee {
        public Manager(String name) { super(name); }
        @Override // Override base method for different logic
        public double calculateSalary() { return baseSalary * 1.5; } // 50% bonus
    }

    // Derived Class 2
    public static class Developer extends Employee {
        public Developer(String name) { super(name); }
        @Override // Override base method for different logic
        public double calculateSalary() { return baseSalary * 1.2; } // 20% bonus
    }

    public static void main(String[] args) {
        Employee e1 = new Manager("Anu");
        Employee e2 = new Developer("Rohit");

        System.out.printf("Manager (%s) Salary: %.2f%n", e1.name, e1.calculateSalary());
        System.out.printf("Developer (%s) Salary: %.2f%n", e2.name, e2.calculateSalary());
    }
}




// File: SuperOverriding.java
package co5.overriding;

/** Subclass overrides method and uses super to call the parent method. */
public class SuperOverriding {

    public static class Parent {
        public void display() {
            System.out.println("Parent: Initiating common display logic.");
        }
    }

    public static class Child extends Parent {
        @Override
        public void display() {
            System.out.println("Child: Starting specialized logic.");
            super.display(); // Call the overridden method in the Parent class
            System.out.println("Child: Adding specific content.");
        }
    }

    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}




// File: FinalMethod.java
package co5.overriding;

/** Use of final keyword to prevent method overriding. */
public class FinalMethod {

    public static class BaseClass {
        // final method: cannot be overridden by any subclass
        public final void securityCheck() {
            System.out.println("BaseClass: Performing critical security check (FINAL).");
        }

        public void normalMethod() {
            System.out.println("BaseClass: Normal method.");
        }
    }

    public static class DerivedClass extends BaseClass {
        @Override
        public void normalMethod() {
            System.out.println("DerivedClass: Overridden normal method.");
        }

        // Attempting to override securityCheck() here would cause a COMPILE-TIME ERROR
        /*
        @Override
        public void securityCheck() {
            System.out.println("DerivedClass: Attempting to override security check.");
        }
        */
    }

    public static void main(String[] args) {
        DerivedClass d = new DerivedClass();
        d.normalMethod();
        d.securityCheck(); // Calls the unchangeable parent method
    }
}




// File: ToStringOverride.java
package co5.overriding;

/** Override the toString() method to provide meaningful object representation. */
public class ToStringOverride {

    public static class Employee {
        String name;
        int id;

        public Employee(String name, int id) {
            this.name = name;
            this.id = id;
        }

        @Override // Override method from java.lang.Object
        public String toString() {
            return "Employee [ID: " + id + ", Name: " + name + "]";
        }
    }

    public static void main(String[] args) {
        Employee e = new Employee("Vivek", 305);
        // When printing the object reference, toString() is called implicitly
        System.out.println("Employee Details: " + e);
    }
}




// File: OverridingEnhancement.java
package co5.overriding;

/** Method overriding enhances functionality based on object type. */
public class OverridingEnhancement {

    public static class Customer {
        public double calculateDiscount(double purchaseAmount) {
            return purchaseAmount * 0.05; // 5% base discount
        }
    }

    // Subclass enhances the functionality
    public static class PremiumCustomer extends Customer {
        @Override
        public double calculateDiscount(double purchaseAmount) {
            // Enhanced functionality: 15% discount for Premium
            return purchaseAmount * 0.15;
        }
    }

    public static void main(String[] args) {
        Customer regular = new Customer();
        Customer premium = new PremiumCustomer();

        double amount = 500.0;
        System.out.printf("Regular Discount: %.2f%n", regular.calculateDiscount(amount));
        System.out.printf("Premium Discount: %.2f%n", premium.calculateDiscount(amount));
    }
}




// File: AbstractShape.java
package co5.abstraction;

/** Abstract class enforcing area calculation. */
public class AbstractShape {

    // Abstract Class: Cannot be instantiated, provides a template
    public static abstract class Shape {
        // Abstract method: must be implemented by concrete subclasses
        public abstract double area();

        // Concrete method (shared behavior)
        public void displayInfo() {
            System.out.println("Calculating area for a geometric shape.");
        }
    }

    public static class Circle extends Shape {
        private double radius;
        public Circle(double r) { this.radius = r; }

        @Override // Implementation of the abstract method is mandatory
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    public static class Rectangle extends Shape {
        private double length;
        private double width;
        public Rectangle(double l, double w) { this.length = l; this.width = w; }

        @Override // Implementation of the abstract method is mandatory
        public double area() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        Shape c = new Circle(5.0);
        Shape r = new Rectangle(4.0, 6.0);

        c.displayInfo();
        System.out.printf("Circle Area: %.2f%n", c.area());

        r.displayInfo();
        System.out.printf("Rectangle Area: %.1f%n", r.area());
    }
}





// File: AbstractPayment.java
package co5.abstraction;

/** Abstraction used to define a common payment process. */
public class AbstractPayment {

    // Abstract class defines the core process (pay)
    public static abstract class Payment {
        protected double amount;
        public Payment(double amount) { this.amount = amount; }
        public abstract void pay(); // Must be implemented
    }

    public static class CardPayment extends Payment {
        public CardPayment(double amount) { super(amount); }
        @Override
        public void pay() {
            System.out.printf("Processing Card Payment of %.2f. Waiting for bank approval...%n", amount);
        }
    }

    public static class UPIPayment extends Payment {
        public UPIPayment(double amount) { super(amount); }
        @Override
        public void pay() {
            System.out.printf("Processing UPI Payment of %.2f. Scanning QR code...%n", amount);
        }
    }

    public static void main(String[] args) {
        Payment p1 = new CardPayment(150.0);
        Payment p2 = new UPIPayment(80.50);

        p1.pay();
        p2.pay();
    }
}




// File: AbstractVehicle.java
package co5.abstraction;

/** Abstract class used to enforce mandatory methods. */
public class AbstractVehicle {

    // Abstract class enforces the rule: all Vehicles MUST have start and stop methods
    public static abstract class Vehicle {
        public abstract void start();
        public abstract void stop();

        // Template method utilizing the abstract methods
        public final void travel() {
            start();
            System.out.println("Vehicle is cruising...");
            stop();
        }
    }

    public static class Car extends Vehicle {
        @Override public void start() { System.out.println("Car: Engine started."); }
        @Override public void stop() { System.out.println("Car: Engine stopped."); }
    }

    public static class Bike extends Vehicle {
        @Override public void start() { System.out.println("Bike: Kicking off the engine."); }
        @Override public void stop() { System.out.println("Bike: Applying brakes and idling."); }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.travel();
        System.out.println("---");
        v2.travel();
    }
}




// File: MultipleInheritanceInterface.java
package co5.interfaces;

/** Implementing multiple interfaces to achieve multiple inheritance of type. */
public class MultipleInheritanceInterface {

    public interface Printable {
        void print();
    }

    public interface Scannable {
        void scan();
    }

    // A class can implement multiple interfaces
    public static class SmartPrinter implements Printable, Scannable {
        @Override
        public void print() {
            System.out.println("SmartPrinter: Document is printing...");
        }

        @Override
        public void scan() {
            System.out.println("SmartPrinter: Document is scanning...");
        }
    }

    public static void main(String[] args) {
        SmartPrinter sp = new SmartPrinter();
        sp.print();
        sp.scan();
    }
}




// File: TaxableInterface.java
package co5.interfaces;

/** Interface Taxable enforcing tax calculation rule. */
public class TaxableInterface {

    // Interface defines the tax rule
    public interface Taxable {
        double calculateTax();
    }

    public static class Employee implements Taxable {
        private final double annualSalary;
        public Employee(double salary) { this.annualSalary = salary; }

        @Override
        public double calculateTax() {
            return annualSalary * 0.10; // 10% tax for employees
        }
    }

    public static class Freelancer implements Taxable {
        private final double annualIncome;
        public Freelancer(double income) { this.annualIncome = income; }

        @Override
        public double calculateTax() {
            return annualIncome * 0.15; // 15% tax for freelancers
        }
    }

    public static void main(String[] args) {
        Taxable t1 = new Employee(60000);
        Taxable t2 = new Freelancer(40000);

        System.out.printf("Employee Tax: %.2f%n", t1.calculateTax());
        System.out.printf("Freelancer Tax: %.2f%n", t2.calculateTax());
    }
}




// File: InterfaceConversion.java
package co5.interfaces;

/** Converting concrete class design to interface-based for flexibility. */
public class InterfaceConversion {

    // Interface: defines the contract (flexible design)
    public interface Logger {
        void log(String message);
    }

    // Implementation 1: File Logger
    public static class FileLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println("FILE LOG: " + message);
        }
    }

    // Implementation 2: Console Logger
    public static class ConsoleLogger implements Logger {
        @Override
        public void log(String message) {
            System.out.println("CONSOLE LOG: " + message);
        }
    }

    public static void main(String[] args) {
        // Can easily swap logger implementation without changing main logic
        Logger myLogger;

        // Change this line to switch implementation
        boolean useFile = true;

        if (useFile) {
            myLogger = new FileLogger();
        } else {
            myLogger = new ConsoleLogger();
        }

        myLogger.log("Application started successfully.");
    }
}





// File: FunctionalInterfaceLambda.java
package co5.interfaces;

/** Use of functional interface and lambda expression. */
public class FunctionalInterfaceLambda {

    // Functional Interface: An interface with exactly one abstract method
    @FunctionalInterface
    public interface Calculator {
        int perform(int x);
    }

    public static void main(String[] args) {
        // Lambda Expression implementation of the Calculator interface
        Calculator square = (n) -> n * n; // (parameter) -> { body }

        Calculator triple = (n) -> n * 3;

        System.out.println("Square of 9: " + square.perform(9));
        System.out.println("Triple of 9: " + triple.perform(9));
    }
}




// File: CompileTimePolymorphism.java
package co5.polymorphism;

/** Demonstrates compile-time (static) polymorphism using method overloading. */
public class CompileTimePolymorphism {

    public static class Adder {
        // Overloaded method 1 (different parameter types)
        public int add(int a, int b) {
            System.out.print("Int addition: ");
            return a + b;
        }

        // Overloaded method 2 (different parameter types)
        public double add(double a, double b) {
            System.out.print("Double addition: ");
            return a + b;
        }
    }

    public static void main(String[] args) {
        Adder adder = new Adder();
        // The compiler determines which 'add' method to call based on the arguments' types.
        System.out.println(adder.add(10, 20));       // Calls int version
        System.out.println(adder.add(10.5, 20.5));   // Calls double version
    }
}





// File: RuntimePolymorphism.java
package co5.polymorphism;

/** Demonstrates runtime (dynamic) polymorphism using method overriding and dynamic method dispatch. */
public class RuntimePolymorphism {

    public static class Animal {
        public void makeSound() {
            System.out.println("Animal makes a sound.");
        }
    }

    public static class Dog extends Animal {
        @Override
        public void makeSound() {
            System.out.println("Dog barks.");
        }
    }

    public static class Cat extends Animal {
        @Override
        public void makeSound() {
            System.out.println("Cat meows.");
        }
    }

    public static void main(String[] args) {
        // Array of the Super Class type (Animal)
        Animal[] animals = new Animal[3];
        animals[0] = new Dog(); // Animal reference holds a Dog object
        animals[1] = new Cat(); // Animal reference holds a Cat object
        animals[2] = new Animal();

        for (Animal a : animals) {
            // Runtime Polymorphism: The actual object type (Dog, Cat, or Animal)
            // determines which version of makeSound() is executed at runtime.
            a.makeSound();
        }
    }
}




// File: PolymorphicBilling.java
package co5.polymorphism;

/** Polymorphic calculation based on customer type. */
public class PolymorphicBilling {

    public static class Customer {
        protected double baseBill;
        public Customer(double baseBill) { this.baseBill = baseBill; }

        public double getFinalBill() {
            // Base class applies no discount
            return baseBill;
        }
    }

    public static class PremiumCustomer extends Customer {
        public PremiumCustomer(double baseBill) { super(baseBill); }

        @Override
        public double getFinalBill() {
            // Overridden method applies a discount
            return baseBill * 0.90; // 10% discount
        }
    }

    public static void main(String[] args) {
        // Base class reference can point to derived class objects
        Customer c1 = new Customer(100.0);
        Customer c2 = new PremiumCustomer(100.0);

        // Polymorphism: Calling the same method gives different results
        System.out.printf("Regular Customer Bill: %.2f%n", c1.getFinalBill());
        System.out.printf("Premium Customer Bill: %.2f%n", c2.getFinalBill());
    }
}




// File: DynamicBindingShape.java
package co5.polymorphism;

/** Method accepting a base class reference for dynamic binding. */
public class DynamicBindingShape {

    // Same Shape hierarchy from Q49
    public static abstract class Shape {
        public abstract double area();
    }
    public static class Circle extends Shape {
        private final double radius = 5.0;
        @Override public double area() { return Math.PI * radius * radius; }
    }
    public static class Square extends Shape {
        private final double side = 4.0;
        @Override public double area() { return side * side; }
    }

    // Method accepts the base class reference
    public static void printShapeArea(Shape s) {
        // Dynamic Binding: The specific area() method is resolved at runtime
        System.out.printf("Calculated Area: %.2f%n", s.area());
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        Square sq = new Square();

        System.out.print("Circle Area: ");
        printShapeArea(c); // Passes Circle object

        System.out.print("Square Area: ");
        printShapeArea(sq); // Passes Square object
    }
}





// File: DynamicMethodDispatch.java
package co5.binding;

/** Dynamic Method Dispatch (DMD) - the core mechanism of runtime polymorphism. */
public class DynamicMethodDispatch {

    public static class Reader {
        public void read() { System.out.println("Reader: Default reading process."); }
    }

    public static class TextReader extends Reader {
        @Override public void read() { System.out.println("TextReader: Reading text file content."); }
    }

    public static class XMLReader extends Reader {
        @Override public void read() { System.out.println("XMLReader: Parsing XML structure."); }
    }

    public static void main(String[] args) {
        // 1. Reference type is the superclass
        Reader readerRef;

        // 2. Object created is the subclass (Dog, Cat, etc. from Q58)
        readerRef = new TextReader();
        // Method Dispatch (Late Binding): The JVM looks at the actual object (TextReader)
        readerRef.read();

        readerRef = new XMLReader();
        // Method Dispatch (Late Binding): The JVM executes the XMLReader's method
        readerRef.read();
    }
}




Q62: Demonstrate late binding with overriding and explain how JVM resolves method calls.
This concept is demonstrated fully in Q58 and Q61. The explanation is key:
The JVM resolves the method call at runtime (late binding) by:
        1. Identifying the runtime type (the actual object being referenced, e.g., Dog).
        2. Searching for the method (makeSound()) starting from the runtime type (Dog).
        3. If found, the method is executed. If not, the search moves up the inheritance hierarchy (to Animal) until the method is found.



// File: PaymentGatewayBinding.java
        package co5.binding;

/** Runtime Binding (DMD) improving flexibility by decoupling selection from execution. */
public class PaymentGatewayBinding {

    public static abstract class Gateway {
        public abstract void process(double amount);
    }

    public static class PayPal extends Gateway {
        @Override public void process(double amount) {
            System.out.printf("PayPal: Initiating transfer of %.2f. Fee applies.%n", amount);
        }
    }

    public static class Stripe extends Gateway {
        @Override public void process(double amount) {
            System.out.printf("Stripe: Processing secure transaction for %.2f.%n", amount);
        }
    }

    public static void main(String[] args) {
        Gateway activeGateway; // Reference type

        // Flexibility: Configuration/business logic determines the actual object at runtime
        String configGateway = "Stripe";

        if (configGateway.equals("Stripe")) {
            activeGateway = new Stripe();
        } else {
            activeGateway = new PayPal();
        }

        // The calling code doesn't change, but the behavior does (late binding)
        activeGateway.process(150.0);
    }
}




// File: NotificationBinding.java
package co5.binding;

/** Dynamic binding for different notification channels. */
public class NotificationBinding {

    public static abstract class Notifier {
        public abstract void send(String message);
    }

    public static class EmailNotifier extends Notifier {
        @Override public void send(String message) {
            System.out.println("EMAIL: Sending message: " + message);
        }
    }

    public static class SMSNotifier extends Notifier {
        @Override public void send(String message) {
            System.out.println("SMS: Sending text: " + message);
        }
    }

    public static void main(String[] args) {
        Notifier notifier;

        // Create an SMS object and assign it to the Notifier reference
        notifier = new SMSNotifier();
        notifier.send("Your order has shipped."); // Calls SMSNotifier.send()

        // Create an Email object and assign it to the same Notifier reference
        notifier = new EmailNotifier();
        notifier.send("Welcome to our service."); // Calls EmailNotifier.send()
    }
}




// File: ReflectionMethods.java
package co5.reflection;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/** Reflection to list all methods of a class. */
public class ReflectionMethods {

    public static class SampleClass {
        public void publicMethod() {}
        private void privateMethod(String s) {}
        protected int protectedMethod() { return 0; }
        public static void staticMethod() {}
    }

    public static void main(String[] args) {
        Class<?> cls = SampleClass.class; // Get the Class object for SampleClass
        System.out.println("Methods of " + cls.getName() + ":");

        // getDeclaredMethods() returns all methods (public, private, protected)
        for (Method method : cls.getDeclaredMethods()) {
            System.out.printf("- %s %s (%d params)%n",
                    Modifier.toString(method.getModifiers()), // public, private, static, etc.
                    method.getName(),
                    method.getParameterCount());
        }
    }
}




// File: ReflectionCallMethod.java
package co5.reflection;
import java.lang.reflect.Method;

/** Reflection to call a method dynamically at runtime. */
public class ReflectionCallMethod {

    public static class TaskRunner {
        public void runTask(String taskName) {
            System.out.println("TaskRunner: Running task '" + taskName + "' normally.");
        }
        private void secretTask() {
            System.out.println("TaskRunner: Executing hidden secret task!");
        }
    }

    public static void main(String[] args) throws Exception {
        TaskRunner obj = new TaskRunner();
        Class<?> cls = obj.getClass();

        // 1. Get the Method object by name and parameter types
        Method publicMethod = cls.getMethod("runTask", String.class);
        Method privateMethod = cls.getDeclaredMethod("secretTask");

        // 2. Call the public method
        publicMethod.invoke(obj, "Initialization"); // obj is the instance, "Initialization" is the arg

        // 3. To call the private method, we must set it accessible
        privateMethod.setAccessible(true);
        privateMethod.invoke(obj);
    }
}





// File: ReflectionFields.java
package co5.reflection;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/** Reflection to retrieve fields and values of an object. */
public class ReflectionFields {

    public static class Configuration {
        public int timeout = 1000;
        private String apiToken = "ABC-123"; // Private field
        protected boolean debugMode = true;
    }

    public static void main(String[] args) throws IllegalAccessException {
        Configuration config = new Configuration();
        Class<?> cls = config.getClass();

        System.out.println("Fields and Values of Configuration:");
        // getDeclaredFields() returns all fields (public, private, protected)
        for (Field field : cls.getDeclaredFields()) {
            field.setAccessible(true); // Must set true to read private fields
            String name = field.getName();
            Object value = field.get(config); // Get the value from the specific object instance

            System.out.printf("- %s %s = %s%n",
                    Modifier.toString(field.getModifiers()),
                    name,
                    value);
        }
    }
}





// File: ReflectionConstructor.java
package co5.reflection;
import java.lang.reflect.Constructor;

/** Reflection to check for the existence of specific constructors. */
public class ReflectionConstructor {

    public static class Account {
        public Account() { /* Default constructor */ }
        public Account(String id) { /* Parameterized constructor */ }
        private Account(int balance) { /* Private constructor */ }
    }

    public static void main(String[] args) {
        Class<?> cls = Account.class;

        // Check for default (no-arg) constructor
        try {
            cls.getConstructor(); // Searches for public Account()
            System.out.println("Class has a PUBLIC default constructor.");
        } catch (NoSuchMethodException e) {
            System.out.println("Class does NOT have a PUBLIC default constructor.");
        }

        // Check for parameterized constructor (String)
        try {
            // Must specify the parameter type(s)
            cls.getConstructor(String.class); // Searches for public Account(String)
            System.out.println("Class has a PUBLIC constructor with String parameter.");
        } catch (NoSuchMethodException e) {
            System.out.println("Class does NOT have a PUBLIC constructor with String parameter.");
        }

        // Check for private constructor (need getDeclaredConstructor)
        try {
            cls.getDeclaredConstructor(int.class); // Searches for any Account(int)
            System.out.println("Class has an Account(int) constructor (Private/Protected/Public).");
        } catch (NoSuchMethodException e) {
            System.out.println("Class does NOT have an Account(int) constructor.");
        }
    }
}