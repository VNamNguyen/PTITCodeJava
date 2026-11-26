import java.util.Scanner;
import java.util.Arrays;

public class J02026 {
    public static int n, k;
    public static Integer[] a = new Integer[17];
    public static int[] index = new int[17];
    
    public static void Try(int i) {
        if(i == k + 1) {
            for(int j = 1; j <= k; ++j) {
                System.out.print(a[index[j]] + " ");
            }
            System.out.println();
            return;
        }
        
        for(int j = index[i - 1] + 1; j <= n - k + i; ++j) {
            index[i] = j;
            Try(i + 1);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            n = sc.nextInt();
            k = sc.nextInt();
            for(int i = 1; i <= n; ++i) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a, 1, 1 + n);
            index[0] = 0;
            Try(1);
        }
    }
}
