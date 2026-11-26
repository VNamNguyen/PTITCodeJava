import java.util.Scanner;

public class J02103 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        for (int tc = 1; tc <= t; tc++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] a = new int[n][m];
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append("Test ").append(tc).append(":\n");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    long sum = 0; 
                    for (int k = 0; k < m; k++) {
                        sum += (long) a[i][k] * a[j][k];
                    }
                    sb.append(sum).append(" ");
                }
                sb.append("\n");
            }
            System.out.print(sb.toString());
        }
    }
}