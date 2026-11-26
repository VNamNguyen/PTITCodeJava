import java.util.Scanner;
import java.util.Arrays;

public class J02102 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] a = new int[n * n];
        for(int i = 0; i < n * n; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        int[][] res = new int[n][n];
        int cnt = 0, left = 0, right = n - 1, above = 0, below = n - 1;
        while(left <= right && above <= below) {
            for(int j = left; j <= right; j++) {
                res[above][j] = a[cnt++];
            }
            ++above;
            
            for(int j = above; j <= below; j++) {
                res[j][right] = a[cnt++];
            }
            --right;
            
            for(int j = right; j >= left; j--) {
                res[below][j] = a[cnt++];
            }
            --below;
            
            for(int j = below; j >= above; j--) {
                res[j][left] = a[cnt++];
            }
            ++left;
        }
        
        StringBuilder sb = new StringBuilder();
        for(int[] x : res) {
            for(int c : x) {
                sb.append(c).append(" ");
            }
            sb.append("\n");
        }
        System.out.println(sb.toString());
    }
}
