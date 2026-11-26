import java.util.Scanner;

public class J03026 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            String xauA = sc.next();
            String xauB = sc.next();
            
            if(!xauA.equals(xauB)) {
                System.out.println((int) Math.max(xauA.length(), xauB.length()));
            }else {
                System.out.println(-1);
            }
        }
    }
}
