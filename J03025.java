import java.util.Scanner;

public class J03025 {
    private static boolean ok(String s) {
        int cnt = 0;
        for(int i = 0; i * 2 < s.length(); i++) {
            if(s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                ++cnt;
            }
        }
        return (cnt == 1) || (cnt == 0 && s.length() % 2 != 0);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next().trim();
            System.out.println(ok(s) ? "YES" : "NO");
        }
    }
}
