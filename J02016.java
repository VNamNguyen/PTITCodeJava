import java.util.Scanner;
import java.util.Arrays;

public class J02016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i = 0; i < n; ++i) {
                long x = sc.nextLong();
                a[i] = x * x;
            }
            
            Arrays.sort(a);
            boolean ok = false;
            OUT:
            for(int i = n - 1; i >= 2; --i) {
                int l = 0, r = i - 1;
                while(l < r) {
                    if(a[r] + a[l] == a[i]) {
                        ok = true;
                        break OUT;
                    }else if(a[r] + a[l] < a[i]) {
                        ++l;
                    }else {
                        --r;
                    }
                }
            }
            System.out.println(ok ? "YES" : "NO");
        }
    }
}
