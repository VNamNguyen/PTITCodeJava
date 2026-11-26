import java.util.Scanner;

public class J03008 {
    static boolean ok(String s) {
        if(s.matches("[2357]+") == false) {
            return false;
        }
        for(int i = 0; i < s.length() / 2; i++) {
            if(s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.next();
            System.out.println(ok(s) ? "YES" : "NO");
        }
    }
}
