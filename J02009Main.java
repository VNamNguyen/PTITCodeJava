import java.util.*;

public class J02009Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        List<J02009KhachHang> ds = new ArrayList<>();
        
        while(n-- > 0) {
            int t = sc.nextInt();
            int d = sc.nextInt();
            ds.add(new J02009KhachHang(t, d));
        }
        
        ds.sort((a, b)-> Integer.compare(a.getThoiGianDen(), b.getThoiGianDen()));
        long curTime = 0;
        for(J02009KhachHang i : ds) {
            if(i.getThoiGianDen() > curTime) {
                curTime = i.getThoiGianDen() + i.getThoiGianCheckIn();
            }else {
                curTime += i.getThoiGianCheckIn();
            }
        }
        System.out.println(curTime);
        sc.close();
    }
}
