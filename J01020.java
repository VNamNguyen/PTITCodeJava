import java.util.Scanner;

public class J01020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            long n = sc.nextLong();
            if(n == 0) {
                System.out.println("Impossible");
            }else {
                int cnt = 0;
                long tmp, g = 1;
                boolean[] vs = new boolean[10]; 
                while(cnt  < 10) {
                    tmp = n * g;    
                    while(tmp != 0) {
                        int index = (int) (tmp % 10);
                        if(vs[index] == false) {
                            vs[index] = true;
                            cnt++;
                        }
                        tmp /= 10;
                    }                     
                
                    g++;
                }
                System.out.println(n * (g - 1));
            }
        }
    }
}
