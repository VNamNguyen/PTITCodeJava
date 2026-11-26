import java.util.Scanner;

public class J01008 {
    static Scanner sc = new Scanner(System.in);
    
    public static void solve(int digit) {
        for(int i = 2; i  * i <= digit; ++i) {
            if(digit % i == 0) {
                int cnt = 0;
                while(digit % i == 0) {
                    ++cnt;
                    digit /= i;
                }
                System.out.print(" " + i + "(" + cnt + ")");
            }
        }
        if(digit > 1) {
            System.out.print(" " + digit + "(1)");
        } 
        System.out.println();
    }
    
    public static void main(String[] args) {        
        int t = sc.nextInt();
        for(int i = 1; i <= t; ++i) {
            int digit = sc.nextInt();
            System.out.print("Test " + i + ":");
            solve(digit);
        }
    }
}
