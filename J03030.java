import java.util.Scanner;

public class J03030 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String s = sc.next().trim();
            
            int dpA = 0; // Số bước để tiền tố hiện tại toàn 'A'
            int dpB = 0; // Số bước để tiền tố hiện tại toàn 'B'

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == 'A') {
                    int newA = dpA;
                    int newB = Math.min(dpB + 1, dpA + 1);
                    dpB = newB;
                } else { // c == 'B'
                    int newA = Math.min(dpA + 1, dpB + 1);
                    int newB = dpB;
                    dpA = newA;
                }
            }

            System.out.println(dpA);
        }
        sc.close();
    }
}