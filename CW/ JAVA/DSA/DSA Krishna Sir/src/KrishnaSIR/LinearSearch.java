package KrishnaSIR;

public class LinearSearch
{
    public static int LinearSearchImpl(int a[] , int key)
    {
        for(int i=0 ; i < a.length ; i++)
        {
            if ( a[i] == key)
                return i;
        }
        return -1;
    }
    
    public static void main(String[] args)
    {
        int a[] = {10,30,20,50,28} ;
        int key = 28 ;
        int index = LinearSearchImpl(a,key);
        if ( index == -1 )
        {
            System.out.println("Element not found in Array");
        }
        else
        {
            System.out.println(index);
            System.out.println(a[index]);
        }
    }
}
