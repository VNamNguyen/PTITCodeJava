import java.util.Arrays;
import java.util.Scanner;

public class J02033 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        long[] a = new long[n];
        
        for (int i = 0; i < n; ++i) {
            a[i] = sc.nextLong();
        }

        Arrays.sort(a);

        for (int i = 0; i < n; i++) {
            if (a[i] < 0 && k > 0) {
                a[i] = -a[i];
                k--;
            }
        }

        // Bước 3 & 4: Tính tổng và tìm phần tử nhỏ nhất hiện tại
        long sum = 0;
        long min_val = Long.MAX_VALUE;
        
        for (int i = 0; i < n; i++) {
            sum += a[i];
            if (a[i] < min_val) {
                min_val = a[i];
            }
        }

        if (k % 2 != 0) {
            sum -= 2 * min_val;
        }

        System.out.println(sum);
    }
}