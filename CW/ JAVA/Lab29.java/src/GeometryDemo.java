// Parent class
class Shape {
    double area() {
        return 0; // default implementation
    }
}

// Circle subclass
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Rectangle subclass
class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double l, double b) {
        this.length = l;
        this.breadth = b;
    }

    @Override
    double area() {
        return length * breadth;
    }
}

// Triangle subclass
class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

// Main class
public class GeometryDemo {
    public static void main(String[] args) {

        // Array of Shape (polymorphism)
        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(4, 6);
        shapes[2] = new Triangle(3, 8);

        // Compute areas polymorphically
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("Area of Shape " + (i + 1) + " = " + shapes[i].area());
        }
    }
}
