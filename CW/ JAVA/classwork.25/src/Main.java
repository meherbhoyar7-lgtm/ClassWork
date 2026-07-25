import java.io.DataInputStream;

public class Main {
    public static void main(String[] args)throws Exception
    {
    int a;
        DataInputStream dis=new DataInputStream(System.in);
        System.out.println("Enter a value");
        a=Integer.parseInt(dis.readLine());
        switch (a) {
            default:
                {System.out.println("Day is Invalid");
                 System.out.println("it is dummy day");
                 break ;}
            case 1:
                {System.out.println("Day is Monday");
                 System.out.println("it is my favourite day");
                 break ;}
            case 2:
               { System.out.println("Day is Tuesday");
                 System.out.println("it is my favourite day");
                 break ;}
            case 3:
                {System.out.println("Day is Wednesday");
                 System.out.println("it is my favourite day");
                 break ;}
            case 4:
                {   System.out.println("Day is Thursday");
                    System.out.println("it is my favourite day");
                    break ;}
            case 5:
              { System.out.println("Day is friday");
                System.out.println("it is my favourite day");
                break ;}
            case 6:
               {System.out.println("Day is saturday");
                System.out.println("it is my favourite day");
                break ;}
            case 7:
              { System.out.println("Day is Sunday");
                System.out.println("it is my favourite day");
                break ;}

        }
        System.out.println("it is out of switch block");
    }
}



