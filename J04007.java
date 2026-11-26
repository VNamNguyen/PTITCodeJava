
import java.util.Scanner;

class NhanVien {
    private String maNV, hoTen, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKyHD;
    public NhanVien(String hoTen, String gioiTinh, String ngaySinh, String diaChi, String maSoThue, String ngayKyHD) {
        this.maNV = "00001";
        this.hoTen = hoTen.trim();
        this.gioiTinh = gioiTinh.trim();
        this.ngaySinh = ngaySinh.trim();
        this.diaChi = diaChi.trim();
        this.maSoThue = maSoThue.trim();
        this.ngayKyHD = ngayKyHD.trim();
    }
    
    @Override
    public String toString() {
        return maNV + " " + hoTen + " " + gioiTinh + " " + ngaySinh + " " + diaChi + " " + maSoThue + " " + ngayKyHD; 
    }
}

public class J04007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String hoTen = sc.nextLine();
        String gioiTinh = sc.nextLine();
        String ngaySinh = sc.nextLine();
        String diaChi = sc.nextLine();
        String maSoThue = sc.nextLine();
        String ngayKyHD = sc.nextLine();
        
        NhanVien nv = new NhanVien(hoTen, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKyHD);
        System.out.println(nv.toString());
    }
}
