import java.util.*;

public class J02023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int s = sc.nextInt();
        if(s == 0 || s > n * 9) {
            System.out.println("-1 -1");
        }else {
            int[] minDigit = new int[n];
            int minSum = s - 1;
            for(int i = n - 1; i >= 0; --i) {
                minDigit[i] = Math.min(minSum, 9);
                minSum -= minDigit[i];
            }
            minDigit[0] += 1;
            
            int[] maxDigit = new int[n];
            int maxSum = s;
            for(int i = 0; i < n; ++i) {
                maxDigit[i] = Math.min(9, maxSum);
                maxSum -= maxDigit[i];
            }
            
            for(int x : minDigit) {
                System.out.print(x);
            }
            System.out.print(" ");
            for(int x : maxDigit) {
                System.out.print(x);
            }
            System.out.println();
        }
        
    }
}
