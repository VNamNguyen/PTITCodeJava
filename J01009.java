import java.util.Scanner;

public class J01009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        long n = sc.nextLong();
        long result = 0;
        for(long i = 1; i <= n; ++i) {
            long cnt = 1, tmp = 1;
            while(cnt <= i) {
                tmp *= cnt;
                cnt++;
            }
            result += tmp;
        }
        
        System.out.println(result);
    }
}