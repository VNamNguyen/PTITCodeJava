import java.util.Scanner;
import java.math.BigInteger;

public class J03018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            BigInteger n = sc.nextBigInteger();
            System.out.println(n.mod(BigInteger.valueOf(4)).equals(BigInteger.ZERO) ? "4" : "0");
        }
    }
}
