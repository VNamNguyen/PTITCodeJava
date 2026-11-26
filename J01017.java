import java.util.Scanner;

public class J01017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next();
            boolean ok = true;
            for(int i = 1; i < s.length(); ++i) {
                char word_1 = s.charAt(i - 1);
                char word_2 = s.charAt(i);
                if(word_1 != word_2 - 1 && word_1 != word_2 + 1) {
                    ok = false; 
                    break;
                }
            }
            System.out.println(ok ? "YES" : "NO");
        }
    }
}