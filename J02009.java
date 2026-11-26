import java.util.Arrays;
import java.util.Scanner;

class Khach implements Comparable<Khach>{
    int checkIn, checkOut;
    Khach(int checkIn, int checkOut) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
    
    @Override
    public int compareTo(Khach that) {
        return Integer.compare(this.checkIn, that.checkIn);
    }
}

public class J02009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Khach[] ds = new Khach[n];
        for(int i = 0; i < n; i++) {
            ds[i] = new Khach(sc.nextInt(), sc.nextInt());
        }
        Arrays.sort(ds);
        
        int curTime = 0;
        for(Khach k : ds) {
            if(k.checkIn < curTime) {
                curTime += k.checkOut;
            }else {
                curTime = k.checkIn + k.checkOut;
            }
        }
        System.out.println(curTime);
    }
}
