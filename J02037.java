import java.util.Scanner;

public class J02037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        
        while(t-- > 0) {
            String[] s = sc.nextLine().trim().split("\\s+");
            int chan = 0, le = 0;
            for(String number : s) {
                int endNum = number.charAt(number.length() - 1);
                if(endNum % 2 == 0) {
                    chan++;
                }else {
                    le++;
                }
            }
            
            if(le > chan && s.length % 2 != 0) {
                System.out.println("YES");
            }else if(le < chan && s.length % 2 == 0) {
                System.out.println("YES");
            }else {
                System.out.println("NO");
            }
        }
    }
}
