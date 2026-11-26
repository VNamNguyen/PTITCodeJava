import java.util.Arrays;
import java.util.Scanner;

public class J02024 {
    public static int n;
    public static Integer[] a = new Integer[17];
    public static int[] used = new int[17];
    
    public static void Try(int i) {
        if(i == n) {
            int sum = 0;
            for(int j = 0; j < n; ++j) {
                sum += a[j] * used[j];
            }
            
            if(sum % 2 != 0) {
                for(int j = 0; j < n; ++j) {
                    if(used[j] == 1) {
                        System.out.print(a[j] + " ");
                    }
                }
                System.out.println();
            }
            return;
        }
        
        for(int j = 0; j <= 1; ++j) {
            used[i] = j;
            Try(i + 1);
           
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            n = sc.nextInt();
            for(int i = 0; i < n; ++i) {
                a[i] = sc.nextInt();
            }
            
            Arrays.sort(a, 0, n, (x, y)->Integer.compare(y, x));
            Try(0);
        }
    }
}
