
import java.util.Scanner;

class PhanSo {
    private long tuSo, mauSo;
    public PhanSo() {
        this.tuSo =  0;
        this.mauSo = 1;
    }
    
    public PhanSo(long tuSo, long mauSo) {
        long gcd = gcd(tuSo, mauSo);
        this.tuSo = tuSo / gcd;
        this.mauSo = mauSo / gcd;
    }
    
    private long gcd(long tuSo, long mauSo) {
        while(mauSo != 0) {
            long gcd = tuSo % mauSo;
            tuSo = mauSo;
            mauSo = gcd;
        }
        return tuSo;
    }
    
    public PhanSo sum(PhanSo other) {
        long tu = other.tuSo * this.mauSo + other.mauSo * this.tuSo;
        long mau = this.mauSo * other.mauSo;
        return new PhanSo(tu, mau);
    }
    
    @Override
    public String toString() {
        return tuSo + "/" + mauSo;
    }
}

public class J04004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        long x = sc.nextLong();
        long y = sc.nextLong();
        long a = sc.nextLong();
        long b = sc.nextLong();
        PhanSo p1 = new PhanSo(x, y);
        PhanSo p2 = new PhanSo(a, b);
        System.out.println(p1.sum(p2).toString());
    }
}
