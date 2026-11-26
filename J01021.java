import java.util.Scanner;

public class J01021 {
    public static long luy_Thua(long a, long b) {
            long MOD = (long) 1e9 + 7   ;
            long ans = 1;
            while(b > 0) {
                if(b % 2 != 0) {
                    ans = ans * a % MOD;
                }
                a = a * a % MOD;
                b /= 2;
            }
            return ans;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while(true) {            
            long a = sc.nextLong();
            long b = sc.nextLong();
            if(a == 0 && b == 0) break; 
            
            long res = luy_Thua(a, b);
            System.out.println(res);
        }
    }
}
