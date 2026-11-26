import java.util.*;

public class J02019 {
    private static final int MAX = 1000005;
    private static int[] uoc = new int[MAX];
    
    private static void sangUoc() {
        for(int i = 1; i < MAX; ++i) {
            for(int j = i * 2; j < MAX; j += i) {
                uoc[j] += i;
            }
        }
    }
    
    public static void main(String[] args) {
        sangUoc();
        
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a > b) {
            int temp = a;
            a = b; 
            b = temp;
        }
        
        int cnt = 0;
        for(int i = a; i <= b; ++i) {
            if(uoc[i] > i) {
                cnt++;
            }
        }
        
        System.out.println(cnt);
    }
}
