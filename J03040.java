import java.util.Scanner;

public class J03040 {
    private static boolean laSoDep(String s) {
        char digit1 = s.charAt(0), digit2 = s.charAt(1), digit3 = s.charAt(2), 
                      digit4 = s.charAt(3), digit5 = s.charAt(4);
        if(digit1 == digit2 && digit2 == digit3 && digit4 == digit5) {
            return true;
        }
        
        if(digit1 < digit2 && digit2 < digit3 && digit3 < digit4 && digit4 < digit5) {
            return true;
        }
        
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) != '6' && s.charAt(i) != '8') {
                return false;
            }
        }
        
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String bienSo = sc.next().trim();
            String digit = bienSo.substring(5, 8) + bienSo.substring(9);
            System.out.println(laSoDep(digit) ? "YES" : "NO");
        }
    }
}
