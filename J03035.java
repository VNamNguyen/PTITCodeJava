
import java.util.Scanner;

public class J03035 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String a = sc.next().trim();
            String b = sc.next().trim();
            long ans = 0;
            int n = a.length();
            for(int i = 0; i < n; i++) {
                char cA = a.charAt(i);
                char cB = b.charAt(i);
                if(cA == cB) {
                    continue;
                }
                
                int cntQ = 0; 
                for(int j = i + 1; j < n; ++j) {
                    if(a.charAt(j) == '?') {
                        cntQ++;
                    }
                }
                
                if(cA == '?') {
                    ans += ('9' - cB) * (long) Math.pow(10, cntQ);
                }else if(cA > cB) {
                    ans += (long) Math.pow(10, cntQ);
                    break;
                }else if(cA < cB) {
                    break;
                }
            }
            
            System.out.println(ans);
        }
    }
}
