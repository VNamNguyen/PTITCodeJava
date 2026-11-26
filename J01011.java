import java.util.Scanner;

public class J01011 {
    public static int gcd(int a, int b) {
        while(b != 0) {
            int tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            long lcm_ab = 1L * a / gcd(a, b) * b;
            System.out.println(lcm_ab + " " + gcd(a, b));
        }
    }
}
