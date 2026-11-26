import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class J07010 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("SV.in"));
            int n = Integer.parseInt(sc.nextLine());
            
            for (int i = 1; i <= n; i++) {
                String ten = sc.nextLine();
                String lop = sc.nextLine();
                String ngaySinh = sc.nextLine();
                float gpa = Float.parseFloat(sc.nextLine());
                
                J07010_SinhVien sv = new J07010_SinhVien(i, ten, lop, ngaySinh, gpa);
                System.out.println(sv);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }   
    
    }
}