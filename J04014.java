import java.util.Scanner;

class PhanSo {
    private long tuC, mauC, tuD, mauD;
    
    public PhanSo(long tuA, long mauA, long tuB, long mauB) {
        tuC = (mauA * tuB + mauB * tuA) * (mauB * tuA + mauA * tuB);
        mauC = mauA * mauA * mauB * mauB;
        tuD = tuA * tuB * tuC;
        mauD = mauA * mauB * mauC;
        
        long gcdC = gcd(tuC, mauC);
        this.tuC = tuC / gcdC;
        this.mauC = mauC / gcdC;
        
        long gcdD = gcd(tuD, mauD);
        this.tuD = tuD / gcdD;
        this.mauD = mauD / gcdD;
    }
    
    private long gcd(long tu, long mau) {
        tu = Math.abs(tu);
        mau = Math.abs(mau);
        while(mau != 0) {
            long tmp = tu % mau;
            tu = mau;
            mau = tmp;
        }
        return tu;
    }
    
    @Override
    public String toString() {
        return tuC + "/" + mauC + " " + tuD + "/" + mauD;
    }
}

public class J04014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            PhanSo ps = new PhanSo(sc.nextLong(), sc.nextLong(), sc.nextLong(), sc.nextLong());
            System.out.println(ps.toString());
        }
    }
}
