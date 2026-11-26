import java.util.Scanner;

public class J01004 {
    public static boolean is_Prime(int digit) {
        if(digit < 2) return false;
        for(int i = 2; i * i <= digit; ++i) {
            if(digit % i == 0) return false;
        }   
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            int digit = sc.nextInt();
            System.out.println(is_Prime(digit) ? "YES" : "NO");
        }
    }
}
