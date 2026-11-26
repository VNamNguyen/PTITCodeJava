
import java.util.Scanner;

class SinhVien {
    private String maSV, hoTen, lop, ngaySinh;
    private double gpa;
    SinhVien() {
        maSV = "";
        hoTen = "";
        lop = "";
        ngaySinh = "";
        gpa = 0.0;
    }
    
    SinhVien(String hoTen, String lop, String ngaySinh, double gpa) {
        maSV = "B20DCCN001";
        this.hoTen = hoTen.trim();
        this.lop = lop.trim();
        this.ngaySinh = chuanHoa(ngaySinh);
        this.gpa = gpa;
    }
    
    private String chuanHoa(String ngaySinh) {
        String[] words = ngaySinh.trim().split("\\s+");
        StringBuilder ans = new StringBuilder();
        for(String word : words) {
            ans.append(word);
        }
        if(ans.charAt(1) < '0' || ans.charAt(1) > '9') {
            ans.insert(0, "0");
        }
        
        if(ans.charAt(4) < '0' || ans.charAt(4) > '9') {
            ans.insert(3, "0");
        }
        
        ans.replace(2, 3, "/");
        ans.replace(5, 6, "/");
       
        return ans.toString();
    }
    
    @Override
    public String toString() {
        return maSV + " " + hoTen + " " + lop + " " + ngaySinh + " " + String.format("%.2f", gpa);
    }
}

public class J04006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String hoTen = sc.nextLine();
        String lop = sc.nextLine();
        String ngaySinh = sc.nextLine();
        double gpa = sc.nextDouble();
        
        SinhVien sv = new SinhVien(hoTen, lop, ngaySinh, gpa);
        System.out.println(sv.toString());
    }
}
