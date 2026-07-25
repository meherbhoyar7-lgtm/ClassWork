import java.util.*;

abstract class Statistics {
    int[] data;

    Statistics(int[] data) { this.data = data; }

    abstract double mean();
    abstract double median();
    abstract int mode();
}

class StatsImpl extends Statistics {
    StatsImpl(int[] data) { super(data); }

    double mean() {
        int sum = 0;
        for (int x : data) sum += x;
        return (double) sum / data.length;
    }

    double median() {
        Arrays.sort(data);
        int n = data.length;
        if (n % 2 == 1) return data[n/2];
        return (data[n/2 -1] + data[n/2])/2.0;
    }

    int mode() {
        Map<Integer,Integer> freq = new HashMap<>();
        for (int x : data) freq.put(x, freq.getOrDefault(x,0)+1);
        int mode= data[0], maxFreq = 0;
        for (int k : freq.keySet())
            if (freq.get(k) > maxFreq) { maxFreq = freq.get(k); mode = k; }
        return mode;
    }
}

public class StatisticsDemo {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,4};
        StatsImpl stats = new StatsImpl(arr);
        System.out.println("Mean = " + stats.mean());
        System.out.println("Median = " + stats.median());
        System.out.println("Mode = " + stats.mode());
    }
}
