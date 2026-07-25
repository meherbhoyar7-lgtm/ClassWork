package KrishnaSIR;
public class ArraySum
{
    public static int SumArray(int[] arr)
    {
        int sum = 0;
        for (int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
        }
        return sum;
    }
    public static void main(String[] args)
    {
        int[] arr = {3, 18, 27, 21, 30, 1};
        int result = SumArray(arr);
        System.out.println("Sum Of Array Elements: " + result);
    }
}
