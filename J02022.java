import java.util.*;

public class J02022 {
    private static int n;
    private static boolean[] used = new boolean[15];
    private static int[] a = new int[15];
    
    private static void sinhSoXaCach(int i) {
        if(i == n + 1) {
            for(int j = 1; j <= n; ++j) {
                System.out.print(a[j]);
            }
            System.out.println();
            return;
        }
        
        for(int j = 1; j <= n; ++j) {
            if(!used[j] && Math.abs(j - a[i - 1]) != 1) {
                a[i] = j;
                used[j] = true;
                sinhSoXaCach(i + 1);
                used[j] = false;
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        int t = sc.nextInt();
        while(t-- > 0) {
            n = sc.nextInt();
            Arrays.fill(a, 0);
            Arrays.fill(used, false);
            a[0] = -1;
            sinhSoXaCach(1);
        }
    }
}
