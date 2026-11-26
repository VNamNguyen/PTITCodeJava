import java.util.Scanner;

public class J03036 {
    private static int getSteps(String s, String target) {
        String doubleStr = s + s;
        int idx = doubleStr.indexOf(target);
        if (idx != -1 && idx < s.length()) {
            return idx;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        int n = sc.nextInt();
        String[] s = new String[n];
        for (int i = 0; i < n; i++) {
            s[i] = sc.next().trim();
        }
        
        int len = s[0].length();
        int minTotalSteps = Integer.MAX_VALUE;
        
        for (int i = 0; i < len; i++) {
            String target = s[0].substring(i) + s[0].substring(0, i);
            
            int currentTotalSteps = 0;
            boolean possible = true;
           
            for (int j = 0; j < n; j++) {
                int steps = getSteps(s[j], target);
                if (steps == -1) {
                    possible = false;
                    break;
                }
                currentTotalSteps += steps;
            }
            
            if (possible) {
                minTotalSteps = Math.min(minTotalSteps, currentTotalSteps);
            }
        }
        
        if (minTotalSteps == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(minTotalSteps);
        }
        
        sc.close();
    }
}