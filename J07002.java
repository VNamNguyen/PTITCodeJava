import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class J07002 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("DATA.in"));
            long total = 0;
            while(sc.hasNext()) {
                if(sc.hasNextInt()) {
                    int num = sc.nextInt();
                    total += num;
                }else {
                    sc.next();
                }
            }
            System.out.println(total);
        }catch(FileNotFoundException e) {
            
        }
        
    }
}
