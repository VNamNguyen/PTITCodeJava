import java.util.Scanner;

public class J03022 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder s = new StringBuilder();
        while(sc.hasNextLine()) {
            s.append(sc.nextLine().toLowerCase()).append(" ");
        }
        String[] res = s.toString().split("[\\.\\?!]+");
        for(String word : res) {
            String sentence = word.trim();
            if(sentence.length() > 0) {
                String[] ans = sentence.split("\\s+");
                ans[0] = Character.toUpperCase(ans[0].charAt(0)) + ans[0].substring(1);
                System.out.println(String.join(" ", ans));
            }
        }
    }
}
