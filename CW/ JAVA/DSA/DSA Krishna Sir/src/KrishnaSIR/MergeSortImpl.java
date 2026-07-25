package KrishnaSIR;

public class MergeSortImpl
{
    private static void mergeSort(int[] arr, int l, int h)
    {
        if (l < h)
        {
            int mid = (l + h) / 2;
            mergeSort(arr, l, mid); // LeftArray
            mergeSort(arr, mid + 1, h); // RightArray
            merge(arr, l, mid, h);
        }
    }

    private static void merge(int[] arr, int l, int mid, int h)
    {
        int n1 = mid - l + 1;
        int n2 = h - mid;
        int[] lArr = new int[n1];
        int[] rArr = new int[n2];

        //copying value into left array
        for (int i = 0; i < n1; i++)
        {
            lArr[i] = arr[l + i];
        }

        //copying value into right array
        for (int j = 0; j < n2; j++)
        {
            rArr[j] = arr[mid + 1 + j];
        }

        //initialize 3 variables
        //for merging logic
        int i = 0;
        int j = 0;
        int k = l; // it is not 0 , it should start with 1 .
        while (i < n1 && j < n2)
        {
            if (lArr[i] <= rArr[j])
            {
                arr[k] = lArr[i];
                i++;
            } else {
                arr[k] = rArr[j];
                j++;
            }
            k++;
        }
        while (i < n1)
        {
            arr[k] = lArr[i];
            i++;
            k++;
        }
        while (j < n2)
        {
            arr[k] = rArr[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args)
    {
        int arr[] = { 7 , 33 , 18 , 17 , 45 , 89 , 41};
        for(int n : arr)
        {
            System.out.print(n +"\t") ;
        }
        mergeSort(arr,0, arr.length-1) ;
        System.out.println() ;
        System.out.println("After Sorting :") ;
        for(int n : arr)
        {
            System.out.print(n+"\t");
        }
    }
}