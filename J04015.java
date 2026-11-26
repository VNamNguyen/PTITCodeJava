import java.util.Scanner;

class GiaoVien {
    private String maNgach, hoTen;
    private int bacLuong, phuCap, thuNhap;
    
    public GiaoVien(String maNgach, String hoTen, int luongCoBan) {
        this.maNgach = maNgach.trim();
        this.hoTen = hoTen.trim();
        String chucVu = this.maNgach.substring(0, 2);
        this.bacLuong = Integer.parseInt(this.maNgach.substring(2));
        if(chucVu.equals("HT")) {
            this.phuCap = 2000000;
        }else if(chucVu.equals("HP")) {
            this.phuCap = 900000;
        }else {
            this.phuCap = 500000;
        }
        this.thuNhap = luongCoBan * bacLuong + this.phuCap;
    }
    
    @Override
    public String toString() {
        return maNgach + " " + hoTen + " " + bacLuong + " " + phuCap + " " + thuNhap;
    }
}

public class J04015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        GiaoVien gv = new GiaoVien(sc.nextLine(), sc.nextLine(), sc.nextInt());
        System.out.println(gv.toString());
    }
}
