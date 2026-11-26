import java.util.Scanner;

public class J02036 {
    public static int gcd(int a, int b) {
        while(b > 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
    
    public static int lcm(int a, int b) {
        int x = gcd(a, b);
        return a / x * b;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; ++i) {
                a[i] = sc.nextInt();
            }
            
            int[] b = new int[n + 1];
            b[0] = a[0];
            b[n] = a[n - 1];
            for(int i = 1; i < n; ++i) {
                b[i] = lcm(a[i - 1], a[i]);
            }
            for(int c : b) {
                System.out.print(c  + " ");
            }
            System.out.println();
        }
    }
}