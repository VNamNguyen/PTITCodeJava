public class J07010_SinhVien {
    private String maSV, ten, lop, ngaySinh;
    private float gpa;

    public J07010_SinhVien(int id, String ten, String lop, String ngaySinh, float gpa) {
        this.maSV = String.format("B20DCCN%03d", id);
        this.ten = ten;
        this.lop = lop;
        this.gpa = gpa;
        
        StringBuilder sb = new StringBuilder(ngaySinh);
        if (sb.charAt(1) == '/') {
            sb.insert(0, "0");
        }
        if (sb.charAt(4) == '/') {
            sb.insert(3, "0");
        }
        this.ngaySinh = sb.toString();
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %.2f", maSV, ten, lop, ngaySinh, gpa);
    }
}