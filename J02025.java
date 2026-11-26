import java.util.Arrays;
import java.util.Scanner;

public class J02025 {
    public static final int M = 100000;
    public static int n;
    public static Integer[] a = new Integer[17];
    public static boolean[] isPrime = new boolean[M];
    public static int[] usedA = new int[17];
    
    public static void sangSnt() {
        Arrays.fill(isPrime, 2, M, true);
        for(int i = 2; i * i < M; ++i) {
            if(isPrime[i]) {
                for(int j = i * i; j < M; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }
    
    public static void Try(int i) {
        if(i == n) {
            int sum = 0;
            for(int j = 0; j < n; ++j) {
                sum += a[j] * usedA[j];
            }
            
            if(isPrime[sum]) {
                for(int j = 0; j < n; ++j) {
                    if(usedA[j] == 1) {
                        System.out.print(a[j] + " ");
                    }
                }
                System.out.println();
            }
            return;
        }
        
        for(int j = 0; j <= 1; ++j) {
            usedA[i] = j;
            Try(i + 1);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        sangSnt();
        while(t-- > 0) {
            n = sc.nextInt();
            for(int i = 0; i < n; ++i) {
                a[i] = sc.nextInt();
            }
            
            Arrays.sort(a, 0, n, (x, y) -> Integer.compare(y, x));
            
            Try(0);
        }
    }
}
