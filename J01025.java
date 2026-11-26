import java.util.Scanner;

public class J01025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] toado = new int[8];
        for(int i = 0; i < 8; ++i) {
            toado[i] = sc.nextInt();
        }
        int min_x = Math.min(Math.min(toado[0], toado[2]), Math.min(toado[4], toado[6]));
        int max_x = Math.max(Math.max(toado[0], toado[2]), Math.max(toado[4], toado[6]));
        int min_y = Math.min(Math.min(toado[1], toado[3]), Math.min(toado[5], toado[7]));
        int max_y = Math.max(Math.max(toado[1], toado[3]), Math.max(toado[5], toado[7]));
        int res = Math.max(max_x - min_x, max_y - min_y);
        System.out.println(res * res);
        
        sc.close();
    }
}
