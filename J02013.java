import java.util.Scanner;

public class J02013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            boolean haveSwap = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    haveSwap = true;
                }
            }

            if (!haveSwap) {
                break;
            }

            System.out.printf("Buoc %d:", i + 1);
            for (int k = 0; k < n; k++) {
                System.out.print(" " + a[k]);
            }
            System.out.println();
        }
    }
}