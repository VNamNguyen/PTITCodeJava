import java.util.Scanner;

public class J02035 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            long res = 0;
            for(int i = 0; i < n; ++i) {
                long x = sc.nextLong();
                if(x == 1) {
                    res = i;
                }
            }
            
            System.out.println(res);
        }
    }
}
