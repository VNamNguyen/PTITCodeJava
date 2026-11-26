import java.util.*;

public class J02020 {
    private static int n, k, count = 0;
    private static int[] a = new int[50];
    
    private static void sinhC(int i) {
        if(i == k + 1) {
            for(int j = 1; j <= k; ++j) {
                System.out.print(a[j] + " ");
            }
            System.out.println();
            count++;
            return;
        }
        
        for(int j = a[i - 1] + 1; j <= n - k + i; ++j) {
            a[i] = j;
            sinhC(i + 1);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();  
        a[0] = 0;
        sinhC(1);
        System.out.println("Tong cong co " + count + " to hop");
    }
}
