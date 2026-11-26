import java.util.*;

public class J03020 {
    private static boolean laThuanNghich(String s) {
        for(int i = 0; 2 * i < s.length(); i++) {
            if(s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Map<String, Integer> m = new LinkedHashMap<>();
        int maxLength = 0;
        
        while(sc.hasNext()) {
            String s = sc.next();
            if (laThuanNghich(s)) {
                m.put(s, m.getOrDefault(s, 0) + 1);
                if (s.length() > maxLength) {
                    maxLength = s.length();
                }
            }
        }
        
        for(Map.Entry<String, Integer> entry : m.entrySet()) {
            if(entry.getKey().length() == maxLength) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }
}