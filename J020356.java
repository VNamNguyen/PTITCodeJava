import java.util.Scanner;

public class J020356 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();
        
        if(9 * n < s || (n > 0 && s == 0)) {
            System.out.println("-1 -1");
        }else {
            int s2 = s - 1;
            int[] numMin = new int[n];
            for(int i = n - 1; i > 0; --i) {
                numMin[i] = Math.min(9, s2);
                s2 -= 9;
                if(s2 < 0) {
                    s2 = 0;
                }
            }
            numMin[0] = 1 + s2;
            
            int[] numMax = new int[n];
            for(int i = 0; i < n; ++i) {
                numMax[i] = Math.min(9, s);
                s -= 9;
                if(s < 0) s = 0;
            }
            
            for(int c : numMin) {
                System.out.print(c);
            }
            System.out.print(" ");
            for(int c : numMax) {
                System.out.print(c);
            }
            System.out.println();   
        }
    }
}
