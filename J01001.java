import java.util.Scanner;

public class J01001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chieu_dai = sc.nextInt();
        int chieu_rong = sc.nextInt();
        if(chieu_dai <= 0 || chieu_rong <= 0) {
            System.out.println(0);
        }
        else {
            System.out.println((chieu_dai + chieu_rong) * 2 + " " + chieu_dai * chieu_rong);
        }
    }
}
