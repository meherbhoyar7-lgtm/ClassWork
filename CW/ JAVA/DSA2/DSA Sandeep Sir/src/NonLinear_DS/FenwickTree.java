package NonLinear_DS;

public class FenwickTree {
    private int[] tree;
    private int size;

    public FenwickTree(int size) {
        this.size = size;
        this.tree = new int[size + 1];
    }

    public void update(int index, int delta) {
        while (index <= size) {
            tree[index] += delta;
            index += index & -index;
        }
    }

    public int query(int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= index & -index;
        }
        return sum;
    }

    public int rangeQuery(int left, int right) {
        return query(right) - query(left - 1);
    }

    public void build(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            update(i + 1, arr[i]);
        }
    }

    // Fixed: static nested class
    public static class Main {
        public static void main(String[] args) {
            int[] arr = {3, 1, 4, 1, 5};

            FenwickTree ft = new FenwickTree(5);
            ft.build(arr);

            System.out.println(ft.query(3));       // 8
            System.out.println(ft.rangeQuery(2, 4)); // 6

            ft.update(3, 2);
            System.out.println(ft.query(3));       // 10
        }
    }
}
