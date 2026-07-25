import java.io.Serial;

public class Main extends Exception
{
    private static final long serialVersionUID = 1L ;
    Main()
    {

    }
    Main(String ex)
    {
        super(ex) ;
    }

    public static void main(String[] args) throws Main
    {
        String name[] = {"anu" , "balu" , "ramu" , "sita" ,"ramya"} ;
        int accno[] = {1245,4567,2568,5689,8975} ;
        int balance[] = {100000 , 200000 , 78000 , 5000 , 89000} ;
        try
        {
            for(int i = 0 ; i<5 ; i++)
            {
                System.out.println(name[i]+"\t"+accno[i]+"\t"+balance[i]);
                if(balance[i]<=10000)
                {
                    Main obj = new Main("balance amount is less than minimum amount so your account will be suspended");
                    throw obj ;
                }
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        finally
        {
            System.out.println("User defined exception implemented successfully");
        }
    }
}