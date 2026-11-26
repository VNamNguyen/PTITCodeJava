import java.util.Scanner;

public class J02034 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; ++i) {
            a[i] = sc.nextInt();
        }
        
        if(a[n - 1] == n) {
            System.out.println("Excellent!");
        }else {
            for(int i = 0; i < n; ++i) {
                int temp = (i == 0 ? 0 : a[i - 1]);
                while(a[i] != temp + 1) {
                    temp = temp + 1;
                    System.out.println(temp);
                }
            }
        }
    }
}
