import java.io.*;

public class ReadNameUsingStreamClassImpl
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter name: ");
        String name=br.readLine();
        System.out.println("Entered name = "+name);
    }
}