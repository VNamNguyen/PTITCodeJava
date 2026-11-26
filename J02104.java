import java.util.Scanner;

public class J02104 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; ++i) {
            for(int j = 1; j <= n; ++j) {
                int x = sc.nextInt();
                if(x == 1 && j > i) {
                    sb.append("(").append(i).append(",").append(j).append(")\n");
                }
            }
        }
        System.out.print(sb);
    }
}
