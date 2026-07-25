import java.util.*;

public class TopStudents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        double[] marks = new double[n];
        System.out.println("Enter marks:");
        for (int i = 0; i < n; i++) marks[i] = sc.nextDouble();

        double total = 0;
        for (double m : marks) total += m;
        System.out.println("Average Marks: " + (total / n));

        // Sort to find top 3
        double[] copy = Arrays.copyOf(marks, n);
        Arrays.sort(copy);

        System.out.println("Top 3 marks:");
        for (int i = n - 1; i >= Math.max(n - 3, 0); i--)
            System.out.println(copy[i]);
    }
}
