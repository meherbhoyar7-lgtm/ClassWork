import org.jetbrains.annotations.NotNull;

public class Main
{
    public static void main(@NotNull String @NotNull [] args)
    {
        for(int i=0 ; i<args.length ; i++)
        {
            System.out.println("First argument is: " + args[i]);
        }
        //addition of arguments
        int n1=Integer.parseInt(args[0]);
        int n2=Integer.parseInt(args[1]);
        System.out.println("First argument:"+n1);
        System.out.println("Second argument:"+n2);
        int result=n1+n2;
        System.out.println("Sum of arguments is"+result);
    }
}
