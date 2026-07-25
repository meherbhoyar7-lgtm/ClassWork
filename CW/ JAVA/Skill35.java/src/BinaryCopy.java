import java.io.*;

public class BinaryCopy {
    public static void main(String[] args) throws Exception {
        FileInputStream fin = new FileInputStream("source.bin");
        FileOutputStream fout = new FileOutputStream("copy.bin");

        long start = System.currentTimeMillis();

        byte[] buffer = new byte[1024];
        int n;
        while ((n = fin.read(buffer)) != -1)
            fout.write(buffer,0,n);

        fin.close(); fout.close();
        long end = System.currentTimeMillis();
        System.out.println("File copied in "+(end-start)+" ms");
    }
}
