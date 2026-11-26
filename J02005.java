import java.util.Scanner;
import java.util.TreeSet;

public class J02005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        
        TreeSet<Integer> setA = new TreeSet<>();
        for (int i = 0; i < m; i++) {
            setA.add(sc.nextInt());
        }
        
        TreeSet<Integer> setB = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            setB.add(sc.nextInt());
        }

        for (Integer x : setA) {
            if (setB.contains(x)) {
                System.out.print(x + " ");
            }
        }
    }
}