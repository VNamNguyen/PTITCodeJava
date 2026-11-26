import java.util.Scanner;

public class J01016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.next();
        int count_4 = 0, count_7 = 0;
        for(char c : s.toCharArray()){
            if(c == '4') {
                count_4++;
            }else if(c == '7') {
                count_7++;
            }
        }
        
        int sum = count_4 + count_7;
        boolean ok = (sum == 4 || sum == 7);
        System.out.println((ok ? "YES" : "NO"));
    }
}
