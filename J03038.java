import java.util.Scanner;

public class J03038 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next().trim();
        int mask = 0;
        for(int i = 0; i < s.length(); i++) {
            mask |= (1 << (s.charAt(i) - 'a'));
        }
        System.out.println(Integer.bitCount(mask));
    }
}
