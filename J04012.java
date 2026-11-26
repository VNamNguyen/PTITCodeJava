import java.util.Scanner;

class NhanVien{
    private static int  maNV = 0;
    private int luongThang, soNgayCong, phuCap, luongCoBan, thuNhap, thuong;
    private String hoTen, chucVu;
    NhanVien(String hoTen, int luongCoBan, int soNgayCong, String chucVu) {
        maNV++;
        this.hoTen = hoTen.trim();
        luongThang = luongCoBan * soNgayCong;
        if(soNgayCong >= 25) {
            thuong = luongThang/5;
        }else if(soNgayCong >= 22) {
            thuong = luongThang/10;
        }else {
            thuong = 0;
        }
        
        if("GD".equals(chucVu)) {
            phuCap = 250000;
        }else if("PGD".equals(chucVu)) {
            phuCap = 200000;
        }else if("TP".equals(chucVu)) {
            phuCap = 180000;
        }else {
            phuCap = 150000;
        }
        
        thuNhap = luongThang + thuong + phuCap;
    }
    
    @Override
    public String toString() {
        return "NV" + String.format("%02d ", maNV) + hoTen + " " + luongThang + " " + thuong + " " + phuCap + " " + thuNhap;
    }
}

public class J04012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String hoTen = sc.nextLine();
        int luongCoBan = Integer.parseInt(sc.next());
        int soNgayCong = Integer.parseInt(sc.next());
        String chucVu = sc.next().trim();
        
        NhanVien nv = new NhanVien(hoTen, luongCoBan, soNgayCong, chucVu);
        System.out.println(nv.toString());
    }
}
