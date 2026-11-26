import java.util.Scanner;

public class J03006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.nextLine();
            boolean ok = true;
            for(int i = 0; i <= s.length() / 2; i++) {
                if((int) s.charAt(i) % 2 != 0 || s.charAt(i) != s.charAt(s.length() - i - 1)) {
                    ok = false;
                    break;
                }
            } 
            System.out.println(ok == true ? "YES" : "NO");
        }
    }
}
