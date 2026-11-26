import java.util.Scanner;

public class J03024 {
    private static boolean laDayUuThe(String s) {
        int chan = 0, le = 0;
        for(int i = 0; i < s.length(); i++) {
            if((s.charAt(i) - '0') % 2 == 0) {
                ++chan;
            }else {
                ++le;
            }
        }
        return (s.length() % 2 == 0 && chan > le) || (s.length() % 2 != 0 && chan < le);
    }
    
    private static boolean checkValid(String s) {
        if (s.charAt(0) == '0') return false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next().trim();
            if(!checkValid(s)) {
                System.out.println("INVALID");
            }else {
                System.out.println(laDayUuThe(s) ? "YES" : "NO");
            }
        }
    }
}
