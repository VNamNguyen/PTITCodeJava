import java.util.Scanner;

public class J01010 {
    static Scanner sc = new Scanner(System.in);
    
    public static char trans(char c) {
        if(c == '0' || c == '8' || c == '9') return '0';
        if(c == '1') return '1';
        return '2';
    }
    
    public static void solve() {
        String digit = sc.next();
        StringBuilder s = new StringBuilder();
        boolean check = true;
        
        for(char c : digit.toCharArray()) {
            if(trans(c) == '2') {
                check = false;
                break;
            }else {
                s.append(trans(c));
            }
        }
        
        while(check && s.length() > 0 && s.charAt(0) == '0') {
            s.deleteCharAt(0);
        }
        
        String res = s.toString();
        System.out.println((check && s.length() > 0) ? res : "INVALID");
    }
    
    public static void main(String[] args) {    
        int t = sc.nextInt();
        while(t-- > 0) {
            solve();
        }
    }
}
