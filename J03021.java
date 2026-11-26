import java.util.Scanner;

public class J03021 {
    private static final int[] KEYMAP = {
        2, 2, 2,
        3, 3, 3,
        4, 4, 4, 
        5, 5, 5, 
        6, 6, 6, 
        7, 7, 7, 7,
        8, 8, 8,
        9, 9, 9, 9
    };
    
    private static boolean laThuanNghich(String s) {
        for(int i = 0; i * 2 < s.length(); i++) {
            if(KEYMAP[s.charAt(i) - 'a'] != KEYMAP[s.charAt(s.length() - 1 - i) - 'a']) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            String s = sc.next().toLowerCase();
            System.out.println(laThuanNghich(s) ? "YES" : "NO");
        }
    }
}
