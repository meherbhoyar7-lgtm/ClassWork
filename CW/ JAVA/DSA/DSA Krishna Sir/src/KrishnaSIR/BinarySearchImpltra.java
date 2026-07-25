package KrishnaSIR;
import java.util.Arrays;

public class BinarySearchImpltra {
    public static int BinarySearch( int a[] , int key )
    {
        int l = 0 ; int h = a.length - 1 ; int mid = 0 ;
        while ( l <= h )
        {
            mid = ( l + h ) / 2 ;
            if ( key == a[mid])
            {
                return mid ;
            }
            else if ( key < a[mid])
            {
                h = mid - 1 ;
            }
            else
            {
                l = mid + 1 ;
            }
        }
        return -1 ;
    }
    public static void main(String[] args)
    {
        int a[] = {8, 29, 2, 20, 28, 18};
        Arrays.sort(a);
        int key = 28 ;
        System.out.println("Element found at : " +BinarySearch(a,key));
    }
}