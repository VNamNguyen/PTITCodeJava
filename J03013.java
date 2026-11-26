import java.util.Scanner;
import java.math.BigInteger;

public class J03013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();
            BigInteger a = new BigInteger(s1);
            BigInteger b = new BigInteger(s2);
            int len = Math.max(s1.length(), s2.length());
            BigInteger s = a.subtract(b).abs();
            StringBuilder res = new StringBuilder(s.toString());
            if(res.length() < len) {
                res.insert(0, "0");
            }
            
            System.out.println(res);
        }
    }
}
