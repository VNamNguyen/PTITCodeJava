
import java.util.Scanner;

class Pair<K, V> {
    private K first;
    private V second;
    private static final int MAX = (int) 10e6;
    private static boolean ok = true;
    private static boolean[] snt = new boolean[MAX];
    
    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }
    
    public boolean isPrime() {
        if(ok == true) {
            sangSnt();
            ok = false;
        }
        int a = 0, b = 0;
        if(first instanceof Integer && second instanceof Integer) {
            a = (Integer) first;
            b = (Integer) second;
        }
        return snt[a] && snt[b];
    }
    
    public static void sangSnt() {
       snt[0] = false;
       snt[1] = false;
       for(int i = 2; i < MAX; i++) {
           snt[i] = true;
       }
       
       for(int i = 2; i * i < MAX; i++) {
           if(snt[i] == true) {
               for(int j = i * i; j < MAX; j += i) { 
                   snt[j] = false;
               }
           }
       }
    }
    
    @Override
    public String toString() {
        return this.first + " " + this.second;
    }
}

public class J04020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            boolean check = false;
            for (int i = 2; i <= 2 * Math.sqrt(n); i++) {
                Pair<Integer, Integer> p = new Pair<>(i, n - i);
                if (p.isPrime()) {
                    System.out.println(p);
                    check = true;
                    break;
                }
            }
            if (!check) {
                System.out.println(-1);
            }
        }
    }
}
