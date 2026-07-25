abstract class Eval {
    double m;
    Eval(double m) {this.m = m;}
    abstract char grade();
}

class UG extends Eval {
    UG(double m) {super(m);}
    char grade() {return m>=90?'A':m>=80?'B':m>=70?'C':'F';}
}

class PG extends Eval {
    PG(double m) {super(m);}
    char grade() {return m>=80?'A':m>=70?'B':m>=60?'C':'F';}
}

public class Grade {
    public static void main(String[] args) {
        java.util.Scanner s = new java.util.Scanner(System.in);
        System.out.print("Name:Marks:Level(1=UG/2=PG)? ");
        String n = s.next(); double m = s.nextDouble(); int l = s.nextInt();
        Eval e = l==2 ? new PG(m) : new UG(m);
        System.out.println(n + ": " + e.grade());
    }
}
