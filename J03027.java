import java.util.Scanner;
import java.util.Stack;

public class J03027 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s = sc.next().trim();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(!st.empty() && c == st.peek()) {
                st.pop();
            }else {
                st.push(c);
            }
        }
        
        if(st.empty()) {
            System.out.println("Empty String");
        }else {
            for(char c : st) {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}
