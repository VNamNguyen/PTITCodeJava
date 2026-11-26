import java.util.Scanner;

public class J02004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0; i < n; ++i) {
                arr[i] = sc.nextInt();
            }
            
            boolean ok = true;
            for(int i = 0; i < n / 2; ++i) {
                if(n > 0 && arr[i] != arr[n - i - 1]) {
                    ok = false;
                    break;
                }
            }
            System.out.println(ok ? "YES" : "NO");
        }
    }
}
