import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Enter any character");
        Scanner s1=new Scanner(System.in);
        char ch=s1.next().charAt(0);
        int a=97;
        System.out.println("Entered character is:"+Character.isLetter(ch));
        System.out.println("Entered character is:"+Character.isDigit(ch));
        System.out.println("Entered character is:"+Character.isWhitespace(ch));
        System.out.println("Entered character is:"+Character.isLetterOrDigit(ch));
        System.out.println("Entered character is:"+Character.isLowerCase(ch));
        System.out.println("Entered character is:"+Character.isUpperCase(ch));
        System.out.println("Entered character is:"+Character.toLowerCase(ch));
        System.out.println("Entered character is:"+Character.toUpperCase(ch));
        System.out.println("Entered character is:"+Character.toUpperCase(97));
        System.out.println("Entered character is:"+Character.isSpaceChar(ch));
    }
}
