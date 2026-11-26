
import java.util.Scanner;

class ThiSinh{
    private String maThiSinh, hoTen, trangThai;
    private double tongDiem, diemUuTien;
    
    public ThiSinh(String maThiSinh, String hoTen, double diemToan, double diemLy, double diemHoa) {
        this.maThiSinh = maThiSinh.trim();
        this.hoTen = hoTen.trim();
        String maUuTien = this.maThiSinh.substring(0, 3);
        if(maUuTien.equals("KV1")) {
            diemUuTien = 0.5;
        }else if(maUuTien.equals("KV2")) {
            diemUuTien = 1.0;
        }else {
            diemUuTien = 2.5;
        }
        tongDiem = diemToan * 2 + diemLy + diemHoa;
        
        if(tongDiem + diemUuTien - 24 >= -1e-9) {
            trangThai = "TRUNG TUYEN";
        }else {
            trangThai = "TRUOT";
        }
    }
    
    private String formatDiem(double x) {
        if((int) x == x) {
            return String.format("%.0f", x);
        }
        
        return String.format("%.1f", x);
    }
    
    @Override
    public String toString() {
        return maThiSinh + " " + hoTen + " " + formatDiem(diemUuTien) + " " + formatDiem(tongDiem) + " " + trangThai;
    }
}

public class J04013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        ThiSinh ts = new ThiSinh(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println(ts.toString());
    }
}
