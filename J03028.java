import java.util.Scanner;

public class J03028 {
    private static String rotate(String s) {
        int d = 0;
        for(int i = 0; i < s.length(); i++) {
            d += s.charAt(i) - 'A';
        }
     
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            ans.append((char) (((s.charAt(i) - 'A' + d) % 26) + 'A'));
        }
        
        return ans.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next().trim();
            String xau1 = rotate(s.substring(0, s.length() / 2));
            String xau2 = rotate(s.substring(s.length() / 2));
            StringBuilder res = new StringBuilder();
            
            for(int i = 0; i < xau1.length(); i++) {
                int d = xau2.charAt(i) - 'A';
                res.append((char) (((xau1.charAt(i) - 'A' + d) % 26) + 'A'));
            }
            System.out.println(res.toString());
        }
    }
}
