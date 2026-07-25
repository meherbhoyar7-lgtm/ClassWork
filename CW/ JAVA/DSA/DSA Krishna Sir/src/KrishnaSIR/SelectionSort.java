package KrishnaSIR;

public class SelectionSort
{
    public static void selectionSort(int a[])
    {
        int minIndex = 0;
        int size = a.length;
        for (int i = 0; i < size - 1; i++)
        {
            for (int j = i + 1; j < size; j++)
            {
                if (a[minIndex] > a[j])
                {
                    minIndex = j;
                }
            }
            int temp = a[minIndex];
            a[minIndex] = a[i];
            a[i] = temp;
        }
    }

    public static void main(String[] args)
    {
        int a[] = {28, 40, 18, 3, 21, 27};
        selectionSort(a);
        for (int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}