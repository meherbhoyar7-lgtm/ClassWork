package KrishnaSIR;

public class InsertionSort
{
    public static void main(String[] args)
    {
        int a[] = {28, 18, 4, 18, 21, 27, 3, 29, 20, 2};
        for (int i = 1; i < a.length; i++)
        {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key)
            {
                a[j + 1] = a[j];
                j = j - 1;
            }
            a[j + 1] = key;
        }
        System.out.println("After Sort:");
        for (int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " " );
        }
    }
}