class Employee
{
    String name="Aachal";
    int age=19;
    double sal=10000.56;
    //default constructor
    Employee()
    {
        System.out.println("This is default constructor:");
        System.out.println("name is:"+this.name);
        System.out.println("age is:"+this.age);
        System.out.println("salary is:"+this.sal);
    }
    Employee(String name,int age,double sal)
    {
        //left side is instance variable
        //right side is parameter
        this.name = name ;
        this.age = age;
        this.sal = sal;
        System.out.println("name is:"+this.name);
        System.out.println("age is:"+this.age);
        System.out.println("salary is:"+this.sal);
        this.display();
    }
    void display()
    {
        System.out.println("name is:"+this.name);
        System.out.println("age is:"+this.age);
        System.out.println("salary is:"+this.sal);
    }
}
    public class Main

{
    public static void main(String[] args)
    {
        Employee e1=new Employee();
        Employee e2=new Employee("Balayah",62,1000.56);
    }
}