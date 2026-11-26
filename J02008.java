import java.util.Scanner;
import java.math.BigInteger;

public class J02008 {
    public static BigInteger[] res = new BigInteger[105];
    
    public static int digit(int j) {
        boolean ok = true;
        int tmp = j;
        for(int i = 2; i * i <= j; ++i) {
            while(j % i == 0) {
                j /= i;
                ok = false;
            }
            
            if(j == 1) {
                return i;
            }
            
            if(!ok) {
                break;
            }
        }
        if(tmp == j) {
            return tmp;
        }
        
        return 1;
    }
    
    public static void solve() {
        res[1] = BigInteger.valueOf(1);
        for(int i = 2; i < 105; ++i) {
            res[i] = res[i - 1].multiply(BigInteger.valueOf(digit(i)));
        }    
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        solve();
        while(t-- > 0) {
            int n = sc.nextInt();
            System.out.println(res[n]);
        }
    }
}
