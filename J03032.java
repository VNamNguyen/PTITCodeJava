import java.util.Scanner;
public class J03032 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String[] words = sc.nextLine().trim().split("\\s+");
            StringBuilder res = new StringBuilder();
            for(String s : words) {
                for(int i = s.length() - 1; i >= 0; --i) {
                    res.append(s.charAt(i));
                }
                res.append(" ");
            }
            System.out.println(res.toString());
        }
    }
}
