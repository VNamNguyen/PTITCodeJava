
import java.util.Scanner;
import java.util.Arrays;

public class J03037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.next().trim();
        int[] first = new int[26];
        int[] second = new int[26];
        Arrays.fill(first, -1);
        Arrays.fill(second, -1);
        
        for(int i = 0; i < 52; i++) {
            int j = s.charAt(i) - 'A';
            if(first[j] == -1) {
                first[j] = i;
            }else {
                second[j] = i;
            }
        }
        
        int res = 0;
        for(int i = 0; i < 25; i++) {
            for(int j = i + 1; j < 26; j++) {
                boolean in1 = (first[j] > first[i] && first[j] < second[i]);
                boolean in2 = (second[j] > first[i] && second[j] < second[i]);
          
                if (in1 ^ in2) {
                    res++;
                }
            }
        }
        
        System.out.println(res);
    }
}
