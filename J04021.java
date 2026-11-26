import java.util.Scanner;
import java.util.TreeSet;

class IntSet {
    private TreeSet<Integer> set;

    public IntSet(int[] a) {
        this.set = new TreeSet<>();
        for (int x : a) {
            this.set.add(x);
        }
    }

    public IntSet(TreeSet<Integer> set) {
        this.set = set;
    }

    public IntSet union(IntSet other) {
        TreeSet<Integer> res = new TreeSet<>(this.set);
        res.addAll(other.set);
        return new IntSet(res);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int x : this.set) {
            sb.append(x).append(" ");
        }
        return sb.toString().trim();
    }
}

public class J04021 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }
}