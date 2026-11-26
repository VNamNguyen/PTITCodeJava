import java.util.Scanner;

public class J03029 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            String[] words = line.toLowerCase().split("\\s+");
          
            words[0] = Character.toUpperCase(words[0].charAt(0)) + words[0].substring(1);
            
            StringBuilder sb = new StringBuilder();
            int n = words.length;
            
            for (int i = 0; i < n; i++) {
                String word = words[i];
                if (i == n - 1 && (word.equals(".") || word.equals("!") || word.equals("?"))) {
                    if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ') {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    sb.append(word);
                } else {
                    sb.append(word);
                    if (i < n - 1) {
                        sb.append(" ");
                    }
                }
            }
            
            char lastChar = sb.charAt(sb.length() - 1);
            if (lastChar != '.' && lastChar != '!' && lastChar != '?') {
                sb.append(".");
            }
            
            System.out.println(sb.toString());
        }
        
        sc.close();
    }
}