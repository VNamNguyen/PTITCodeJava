import java.util.Scanner;

public class J01018 {
    public static boolean ok(String s) {
        int res = s.charAt(0) - '0';
        for(int i = 1; i < s.length(); ++i) {
            char word_1 = s.charAt(i - 1);
            char word_2 = s.charAt(i);
            if(word_1 != word_2 - 2 && word_1 != word_2 + 2) {
                return false;
            }
            res += word_2 - '0';
        }
        
        return res % 10 == 0;
    }   
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next();
            System.out.println(ok(s) ? "YES" : "NO");
        }
    }
}