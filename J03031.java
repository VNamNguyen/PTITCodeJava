import java.util.Scanner;

public class J03031 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next().trim();
            int k = sc.nextInt();
            if(s.length() < 26) {
                System.out.println("NO");
                continue;
            }

            int mask = 0;
            for(int i = 0; i < s.length(); i++) {
                mask |= 1 << (s.charAt(i) - 'a');
                if(mask == (1 << 26) - 1) {
                    break;
                }
            }
            
            if(26 - Integer.bitCount(mask) <= k) {
                System.out.println("YES");
            }else {
                System.out.println("NO");
            }
        }
    }
}
