import java.util.Scanner;

public class J01022 {
    static final long[] fibo = new long[93];
    
    public static int res(int n, long k) {
        if(n == 1) {
            return 0;
        }
        
        if(n == 2) {
            return 1;
        }
        
        if(k > fibo[n - 2]) {
            return res(n - 1, k - fibo[n - 2]);
        }
        
        return res(n - 2, k);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        fibo[1] = 1;
        fibo[2] = 1;
        for(int i = 3; i <  93; ++i) {
            fibo[i] = fibo[i - 1] + fibo[i - 2];
        }
        
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            int ans = res(n, k);
            System.out.println(ans);
        }
    }
}
