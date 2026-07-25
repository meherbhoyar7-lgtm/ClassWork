interface DataBase
{
    //only abstract methods
    void connect();
    void disconnect();
}
class Oracle implements DataBase
{
    @Override
    public void connect()
    {
        System.out.println("i want to connect to oracle database");
    }

    @Override
    public void disconnect()
    {
        System.out.println("i want to disconnect from oracle database");
    }
}

class Mysql implements DataBase
{
    @Override
    public void connect()
    {
        System.out.println("i want to connect to Mysql database");
    }

    @Override
    public void disconnect()
    {
        System.out.println("i want to disconnect from Mysql database");
    }
}

public class Main
{
    public static void main(String[] args)
    {
           Oracle o1 = new Oracle() ;
           o1.connect() ;
           o1.disconnect();
           Mysql o2 = new Mysql() ;
           o2.connect() ;
           o2.disconnect();
    }
}
