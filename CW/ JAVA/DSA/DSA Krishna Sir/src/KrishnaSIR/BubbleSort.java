package KrishnaSIR;

public class BubbleSort
{
    public static void bubbleSort(int a[] , int n)
    {
        for ( int i = 0 ; i < n - 1 ; i++)
        {
            for ( int j = 0 ; j < n - i - 1 ; j++)
            {
                if ( a[j] > a[j+1] )
                {
                    int temp = a[j] ;
                    a[j] = a[j+1] ;
                    a[j+1] = temp ;
                }
            }
            System.out.print("");
        }
    }

    public static void main(String[] args)
    {
        int[] a = {5, 1, 4, 2, 8};
        bubbleSort(a, a.length);
        for (int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}