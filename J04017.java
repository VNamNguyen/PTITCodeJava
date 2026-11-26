import java.util.Scanner;

class Matrix{
    private int m, n;
    private int[][] p;
    
    public Matrix(int n, int m) {
        this.n = n; 
        this.m = m;
        p = new int[n][m];
    }
    
    public void nextMatrix(Scanner sc) {
        for(int i = 0; i < this.n; i++) {
            for(int j = 0; j < this.m; j++) {
                this.p[i][j] = sc.nextInt();
            } 
        }
    }
    
    public Matrix trans() {
        Matrix b = new Matrix(m, n);
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                b.p[j][i] = this.p[i][j];
            }
        }
        return b;
    }
    
    public Matrix mul(Matrix other) {
        Matrix res = new Matrix(n, n);
        for(int i = 0; i < this.n; i++) {
            for(int k = 0; k < this.m; k++) {
                for(int j = 0; j < other.m; j++) {
                    res.p[i][j] += this.p[i][k] * other.p[k][j];
                }
            }
        }
        return res;
    }
    
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                res.append(p[i][j]).append(" ");
            }
            res.append("\n");
        }
        return res.toString();
    }
}

public class J04017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
             int n = sc.nextInt(), m = sc.nextInt();
             Matrix a = new Matrix(n,m);
             a.nextMatrix(sc);
             Matrix b = a.trans();
             System.out.println(a.mul(b));
        }
    }
}
