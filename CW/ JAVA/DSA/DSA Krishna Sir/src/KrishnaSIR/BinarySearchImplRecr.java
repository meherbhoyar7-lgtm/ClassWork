package KrishnaSIR;

import java.util.Arrays;

public class BinarySearchImplRecr
{
    public static int binarySearch ( int arr[] , int l , int h , int key)
    {
        if (l>h)
        {
            return -1 ;
        }
        int mid = ( h + l ) / 2 ;
        if ( arr[mid] == key )
        {
            return mid ;
        }
        else if ( key < arr[mid] )
        {
            return binarySearch(arr , l , mid - 1 , key) ;
        }
        else
        {
            return binarySearch(arr , mid + 1 , h , key) ;
        }
    }
    public static void main(String[] args)
    {
        int arr[] = { 8 , 29 , 2 , 20 , 28 , 18};
        Arrays.sort(arr);
        int key = 18 ;
        int index = binarySearch( arr , 0 , arr.length - 1 , key );
        if ( index == -1 )
        {
            System.out.println("Element not found");
        }
        else
        {
            System.out.println("Element found at index : "+index);
        }
    }
}
