import java.util.Scanner;

public class J03005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String[] words = sc.nextLine().trim().toLowerCase().split("\\s+");  //dùng trim thay strip vì codeptit java 9 không hỗ trọ strip
            StringBuilder res = new StringBuilder();
            for(int i = 1; i < words.length; ++i) {
                res.append(Character.toUpperCase(words[i].charAt(0))).append(words[i].substring(1)).append(" ");
            }
            res.deleteCharAt(res.length() - 1).append(", ").append(words[0].toUpperCase());
            System.out.println(res);
        }
    }
}
