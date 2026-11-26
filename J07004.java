import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class J07004 {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(new File("DATA.in"));
            int[] a = new int[1005];
            while(sc.hasNextInt()) {
                a[sc.nextInt()]++;
            }
            for(int i = 0; i < 1005; ++i) {
                if(a[i] != 0) {
                    System.out.println(i + " " + a[i]);
                }
            }
            
        }catch(FileNotFoundException e) {
            
        }
    }
}
