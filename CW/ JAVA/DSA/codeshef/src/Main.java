import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder out = new StringBuilder();
        int T = fs.nextInt();
        while (T-- > 0) {
            int N = fs.nextInt();
            int[] a = new int[N];
            for (int i = 0; i < N; i++) a[i] = fs.nextInt();
            int maxIdx = 0;
            for (int i = 1; i < N; i++) if (a[i] > a[maxIdx]) maxIdx = i;
            if (a[maxIdx] == 0) { // all non-negative, so all zeros -> impossible
                out.append(-1).append('\n');
                continue;
            }
            int secIdx = -1;
            for (int i = 0; i < N; i++) if (i != maxIdx) {
                if (secIdx == -1 || a[i] > a[secIdx]) secIdx = i;
            }
            int oth = -1;
            for (int i = 0; i < N; i++) if (i != maxIdx && i != secIdx) { oth = i; break; }
            // ensure distinct indices; N>=3 guarantees oth!=-1
            out.append((maxIdx+1)).append(' ').append((secIdx+1)).append(' ').append((oth+1)).append('\n');
        }
        System.out.print(out.toString());
    }

    // fast scanner
    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;
        FastScanner(InputStream is) { br = new BufferedReader(new InputStreamReader(is)); }
        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) st = new StringTokenizer(br.readLine());
            return st.nextToken();
        }
        int nextInt() throws IOException { return Integer.parseInt(next()); }
    }
}