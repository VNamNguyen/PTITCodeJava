import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class J01007 {
    public static void main(String[] args) {
        Map<Long, Integer> map = new HashMap<>();
        long u1 = 1;
        long u2 = 1;
        map.put(1L, 1);
        map.put(0L, 1);
        for(int i = 3; i < 93; i++) {
            long digit = u1 + u2;
            u1 = u2;
            u2 = digit;
            map.put(digit, 1);
        }
        
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            long n = sc.nextLong();
            System.out.println(map.containsKey(n) ? "YES" : "NO");
        }
    }
}