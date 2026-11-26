import java.util.Scanner;

public class J01006 {
    public static void main(String[] args) {
        long[] fib = new long[93];
        fib[1] = 1;
        fib[2] = 1;
        for(int i = 3; i < 93; ++i) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            System.out.println(fib[n]);
        }
    }
}
