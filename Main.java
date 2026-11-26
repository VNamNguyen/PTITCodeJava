import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.next().trim();
        int[] st = new int[s.length()];
        int j = 0, res = 0;
        //110110000101
        for(int i = 0; i < s.length(); i++) {
            st[j++] = i;
            if(j > 2) {
                char a = s.charAt(st[j - 3]);
                char b = s.charAt(st[j - 2]);
                char c = s.charAt(st[j - 1]);
                if(a == '1' && b == '0' && c == '0') {
                    j -= 3;
                    int id = -1;
                    if(j > 0) {
                        id = st[j - 1];
                    }
                    res = Math.max(res, i - id);
                }
            }
        }
        System.out.println(res);
    }
}