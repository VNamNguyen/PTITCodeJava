import java.util.Scanner;

public class J03017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            
            int[] st = new int[n];
            int top = 0;
            
            int res = 0;
            
            for (int i = 0; i < n; i++) {
                st[top++] = i;
                if (top >= 3 
                    && s.charAt(st[top - 3]) == '1' 
                    && s.charAt(st[top - 2]) == '0' 
                    && s.charAt(st[top - 1]) == '0') {
                    
                    top -= 3;
                    int lastValidIndex = (top > 0) ? st[top - 1] : -1;
                    res = Math.max(res, i - lastValidIndex);
                }
            }
            
            System.out.println(res);
        }
        
        sc.close();
    }
}