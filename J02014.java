import java.util.Scanner;

public class J02014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n + 1];
            long totalSum = 0;

            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
                totalSum += a[i];
            }

            int ans = -1;
            long leftSum = 0;

            for (int i = 1; i <= n; i++) {
                long rightSum = totalSum - leftSum - a[i];
                if (leftSum == rightSum) {
                    ans = i;
                    break;
                }
                leftSum += a[i];
            }

            System.out.println(ans);
        }
    }
}