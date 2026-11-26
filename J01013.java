import java.util.Scanner;

public class J01013 {
    static final int M = (int) 2e6 + 5;
    static final int[] snt = new int[M];
    
    public static void sang_Snt() {
       for(int i = 2; i < M; ++i) snt[i] = i;
       
       for(int i = 2; i * i < M; ++i) {
           if(snt[i] == i) {
               for(int j = i * i; j < M; j += i) {
                   if(snt[j] == j){
                       snt[j] = i;
                   }
               }
           }
       }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        sang_Snt();
        int t = sc.nextInt();
        long res = 0;
        while(t-- > 0) {
            int n = sc.nextInt();
            while(n > 1) {
                res += snt[n];
                n /= snt[n];
            }
        }
        System.out.println(res);
        sc.close();
    }
}