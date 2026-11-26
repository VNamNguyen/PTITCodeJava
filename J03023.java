import java.util.Map;
import java.util.Scanner;

public class J03023 {
    private static int digit(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next();
            int res = 0;
            for(int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if(i + 1 < s.length() && digit(c) < digit(s.charAt(i + 1))) {
                    res -= digit(c);
                }else {
                    res += digit(c);
                }
            }
            
            System.out.println(res);
        }
    }
}
