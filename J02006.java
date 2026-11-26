import java.util.Scanner;
import java.util.TreeSet;

public class J02006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        n = n + sc.nextInt();
        TreeSet<Integer> s = new TreeSet<>();
        for(int i = 0; i < n; ++i) {
            s.add(sc.nextInt());
        }
        for(int c : s) {
            System.out.print(c + " ");
        }
    }
}
