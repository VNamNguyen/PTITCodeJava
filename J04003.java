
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
    
    @Override
    public String toString() {
        return tuSo + "/" + mauSo;
    }
}

public class J04003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        long tuSo = sc.nextLong();
        long mauSo = sc.nextLong();
        PhanSo res = new PhanSo(tuSo, mauSo);
        System.out.println(res.toString());
    }
}
