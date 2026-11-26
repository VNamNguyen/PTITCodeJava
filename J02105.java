import java.util.Scanner;

public class J02105 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; ++i) {
            sb.append("List(").append(i).append(") =");
            for(int j = 1; j <= n; ++j) {
                int x = sc.nextInt();
                if(x == 1) {
                    sb.append(" ").append(j);
                }
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }
}
