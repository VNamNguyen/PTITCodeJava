import java.util.Scanner;

public class J03007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.nextLine();
            int sum = 0, j = s.length();
            boolean ok = s.charAt(j - 1) == '8';
            for(int i = 0; i < j/2 && ok; i++) {
                if(s.charAt(i) != s.charAt(j - 1 - i)) {
                    ok = false;
                    break;
                }
                sum += 2*(s.charAt(i) - '0');
            }
            if(j % 2 != 0) {
                sum += s.charAt(j / 2) - '0';
            }
            
            System.out.println((sum % 10 == 0 && ok == true) ? "YES" : "NO");
        }
    }
}
