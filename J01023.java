import java.util.Scanner;

public class J01023 {
    private static boolean ok(String digit, String ans) {
        for(int i = 0; i < digit.length(); ++i) {
            char c = digit.charAt(i);
            if(c != '?') {
                if(c != ans.charAt(i)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        sc.nextLine();
        char[] opr = {'+', '-', '*', '/'};
        while(t-- > 0) {
            String digit = sc.nextLine();
            boolean found = false;
            DONE:
            for(int i = 10; i < 100; ++i) {
                for(int j = 10; j < 100; ++j) {
                    for(char c : opr) {
                        int ans = 0;
                        if(c == '+') {
                            ans = i + j;
                        }else if(c == '-') {
                            ans = i - j;
                        }else if(c == '*') {
                            ans = i * j;
                        }else {
                            if(i % j != 0) {
                                continue;
                            }
                            ans = i / j;
                        }
                        
                        if(ans >= 10 && ans <= 99) {
                            String g = i + " " + c + " " + j + " = " + ans;
                            if(ok(digit, g)) {
                                System.out.println(g);
                                found = true;
                                break DONE;
                            }
                        }
                    } 
                }
            }
            if(!found) {
                System.out.println("WRONG PROBLEM!");
            }
        }
    }
}
