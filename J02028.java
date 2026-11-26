import java.util.Scanner;

public class J02028 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while(t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            
            for(int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            
            long currentSum = 0;
            int l = 0;
            boolean ok = false;
            
            for(int r = 0; r < n; r++) {
                currentSum += a[r];
                while(currentSum > k && l <= r) {
                    currentSum -= a[l];
                    l++;
                }
                
                if(currentSum == k && l <= r) {
                    ok = true;
                    break;
                }
            }
            
            System.out.println(ok ? "YES" : "NO");
        }
    }
}