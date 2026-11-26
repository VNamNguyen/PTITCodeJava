import java.util.Scanner;

public class J02106 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int res = 0;
        for(int i = 0; i < n; i++) {
            int sum = 0;
            for(int j = 0; j < 3; j++) {
                int x = sc.nextInt();
                sum += x;
            }
            if(sum > 1) {
                ++res;
            }
        }
        System.out.println(res);
    }
}
