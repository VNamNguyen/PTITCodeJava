
import java.util.Scanner;

public class J04001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            double x = sc.nextDouble();
            double y = sc.nextDouble();
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            J04001Point p1 = new J04001Point(a, b);
            J04001Point p2 = new J04001Point(x, y);
            
            System.out.printf("%.4f\n", p1.distance(p2));
        }
    }
}
