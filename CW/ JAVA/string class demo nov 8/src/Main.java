public class Main
{
    public static void main(String[] args)
    {
        String s1 = "Ramya";
        String s2 = "Krishna";
        char ch[] = {'r', 'a', 'j', 'u'};
        String s3 = new String(ch);
        String s4 = new String("Balu");
        System.out.println("First String is:" + s1);
        System.out.println("Second String is:" + s2);
        System.out.println("third String is:" + s3);
        System.out.println("fourth String is:" + s4);
        System.out.println("concatnation of strings:"+s1.concat(s2));
        System.out.println("Substring of strings "+s2.substring(0,3));
        if(s1.equals(s2))
        {
            System.out.println("Two strings are equal");
        }
        else
        {
            System.out.println("Two strings are not equal");
        }
        if(s1.compareTo(s2)==0)
        {
            System.out.println("Two strings are equal");
        }
        else if(s1.compareTo(s2)>0)
        {
            System.out.println("s1 is bigger than s2");
        }
        else
        {
            System.out.println("s1 is smaller than s2");
        }
        System.out.println("index of strings"+s1.indexOf("a"));
        System.out.println("index of strings"+s1.lastIndexOf("a"));
        System.out.println("strings Uppercase:"+s1.toLowerCase());
        System.out.println("to Uppercase:"+s1.toUpperCase());
        System.out.println("length of the string is:"+s1.length());
        System.out.println("substring of strings:"+s2.substring(1));
    }
}