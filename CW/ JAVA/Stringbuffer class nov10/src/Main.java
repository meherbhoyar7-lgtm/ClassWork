public class Main
{
    public static void main(String[] args)
    {
        String s1="problem solving";
        String s2="using programming java";
        StringBuffer sb1=new StringBuffer(s1);
        StringBuilder sb2=new StringBuilder(s2);
        System.out.println("First string:"+s1);
        System.out.println("Second string:"+s2);
        System.out.println("stringbuffer object:"+sb1);
        System.out.println("stringbuilder object:"+sb2);
        System.out.println("length of sb1:"+sb1.length());
        System.out.println("appending of stringbuffer object is:"+sb1.append(sb2));
        System.out.println("insert of sb objects:"+sb1.insert(7, "Meher"));
        System.out.println("reverse of sb objects:"+sb1.reverse());
        System.out.println("deletion of sb objects:"+sb1.delete(3,9));
        System.out.println(sb1.toString());
    }
}
