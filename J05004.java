import java.util.Scanner;

class SinhVien {
    private static int cntSV = 0;
    private String maSV, hoTen, ngaySinh, lop, diemGPA;
    
    public SinhVien() {
        maSV = "";
        hoTen = "";
        ngaySinh = "";
        lop = "";
        diemGPA = "0.00";
    }
    
    public SinhVien(String hoTen, String lop, String ngaySinh, double diemGPA) {
        cntSV++;
        this.maSV = String.format("B20DCCN%03d", cntSV);
        this.lop = lop.trim();
        StringBuilder sb = new StringBuilder(ngaySinh.trim());
        if(Character.isDigit(sb.charAt(2))) {
           sb.insert(0, "0");
        }
        sb.replace(2, 3, "/");
        if(Character.isDigit(sb.charAt(5))) {
            sb.insert(3, '0');
        }
        sb.replace(5, 6, "/");
        this.ngaySinh = sb.toString();
        this.diemGPA = String.format("%.2f", diemGPA);
        
        this.hoTen = chuanHoaTen(hoTen.trim());
    }
    
    private String chuanHoaTen(String hoTen) {
        String[] words = hoTen.toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String word : words) {
            sb.append(Character.toUpperCase(word.charAt(0)) + word.substring(1, word.length())).append(" ");
        }
        return sb.replace(sb.length() - 1, sb.length(), "").toString();
    }
    
    @Override
    public String toString() {
        return maSV + " " + hoTen + " " + lop + " " + ngaySinh + " " + diemGPA; 
    }
}

public class J05004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            SinhVien sv = new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()));
            System.out.println(sv.toString());
        }
    }
}
