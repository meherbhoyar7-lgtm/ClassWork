package KrishnaSIR;

public class DoubleHashing {
    private int[] table = new int[10];
    private int size = 10;

    DoubleHashing() {
        for (int i = 0; i < size; i++) {
            table[i] = -1;
        }
    }

    //primary Hash Function
    int hash1(int key) {
        return key % size;
    }

    //second hash function ( double hasing )
    int hash2(int key) {
        return 7 - (key % 7);
    }

    //insert
    void insert(int key) {
        int h = hash1(key);
        int step = hash2(key);
        int i = h;
        int j = 0;

        while (table[i] != -1 && table[i] != key) {
            j++;
            i = (h + j * step) % size;
            if (j == size) {
                break;
            }
        }
        table[i] = key;
    }

    //searching
    boolean search(int key) {
        int h = hash1(key);
        int step = hash2(key);
        int i = h;
        int j = 0;

        while (table[i] != -1) {
            if (table[i] == key)
                return true;

            j++;
            i = (h + j * step) % size;
            if (j == size) {
                break;
            }
        }
        return false;
    }

    //deletion
    void delete(int key) {
        int h = hash1(key);
        int step = hash2(key);
        int i = h;
        int j = 0;

        while (table[i] != -1) {
            if (table[i] == key) {
                table[i] = -1;
                return;
            }
            j++;
            i = (h + j * step) % size;
            if (j == size) {
                break;
            }
        }
    }

    void show() {
        for (int x : table) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        DoubleHashing dh = new DoubleHashing();
        dh.show();
        dh.insert(11);
        dh.insert(21);
        dh.insert(32);
        dh.insert(52);
        dh.show();
        System.out.println("Search 21 " + dh.search(21));

    }
}