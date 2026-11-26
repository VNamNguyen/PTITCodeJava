
import java.util.Scanner;

class ThiSinh {
    private String hoTen, ngaySinh;
    double diem1, diem2, diem3;
    public ThiSinh(String hoTen, String ngaySinh, double diem1, double diem2, double diem3) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }
    
    @Override
    public String toString() {
        double sum = Math.round((diem1 + diem2 + diem3) * 1.0);
        return hoTen + " " + ngaySinh + " " + sum;
    }
}

public class J04005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String hoTen = sc.nextLine();
        String ngaySinh = sc.next().trim();
        double diem1 = sc.nextDouble();
        double diem2 = sc.nextDouble();
        double diem3 = sc.nextDouble();
        
        ThiSinh ts = new ThiSinh(hoTen, ngaySinh, diem1, diem2, diem3);
        System.out.println(ts.toString());
    }
}
