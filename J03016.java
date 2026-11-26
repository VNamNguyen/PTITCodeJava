import java.util.Scanner;

public class J03016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.next();
            int ok = 0;
            for(int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                ok = (ok * 10 + c - '0') % 11;
            }
            System.out.println(ok == 0 ? "1" : "0");
        }
    }
}
