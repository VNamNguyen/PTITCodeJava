import java.util.Scanner;

class Matrix {
    private int[][] r;
    private int n, m;
    
    public Matrix(int n, int m) {
        r = new int[n][m];
        this.n = n;
        this.m = m;
    }
    
    public Matrix(int[][] arr) {
        this.r = arr;
        this.n = arr.length;
        this.m = arr[0].length;
    }
    
    public void nextMatrix(Scanner sc) {
        for(int i = 0; i < this.n; i++) {
            for(int j = 0; j < this.m; j++) {
                this.r[i][j] = sc.nextInt();
            }
        }
    }
    
    public Matrix mul(Matrix b) {
        int p = b.m;
        int[][] c = new int[n][p];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < p; j++) {
                for(int k = 0; k < m; k++) {
                    c[i][j] += this.r[i][k] * b.r[k][j];
                }
            }
        }
        return new Matrix(c);
    }
    
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                s.append(this.r[i][j]).append(" ");
            }
            s.append("\n");
        }
        return s.toString().trim();
    }
}

public class J04016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), p = sc.nextInt();
        Matrix a = new Matrix(n, m);
        a.nextMatrix(sc);
        Matrix b = new Matrix(m, p);
        b.nextMatrix(sc);
        System.out.println(a.mul(b));
    }
}
