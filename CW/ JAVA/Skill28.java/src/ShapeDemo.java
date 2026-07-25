interface Shape3D {
    double volume();
}

abstract class Shape2D {
    abstract double area();
}

class Circle extends Shape2D {
    double r;
    Circle(double r){ this.r=r; }
    double area() { return Math.PI*r*r; }
}

class Cylinder extends Circle implements Shape3D {
    double h;
    Cylinder(double r,double h){ super(r); this.h=h; }
    public double volume() { return area()*h; }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        Cylinder cyl = new Cylinder(5,10);
        System.out.println("Circle Area = "+c.area());
        System.out.println("Cylinder Volume = "+cyl.volume());
    }
}
