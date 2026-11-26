import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class J03010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        Map<String, Integer> m = new HashMap<>();
        while(t-- > 0) {
            String[] s = sc.nextLine().toLowerCase().trim().split("\\s+");
            StringBuilder res = new StringBuilder(s[s.length - 1]);
            for(int i = 0; i < s.length - 1; i++) {
                res.append(s[i].charAt(0));
            }
            String username = res.toString();
            if(m.containsKey(username)) {
                int cnt = m.get(username) + 1;
                m.put(username, cnt);
                username += cnt;
            }else {
                m.put(username, 1);
            }
            System.out.println(username + "@ptit.edu.vn");
        }
    }
}
