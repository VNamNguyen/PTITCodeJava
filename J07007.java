import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.TreeSet;

public class J07007 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("VANBAN.in"));
            
            TreeSet<String> set = new TreeSet<>();
            while(sc.hasNext()) {
                set.add(sc.next().toLowerCase());
            }
            for(String s : set) {
                System.out.println(s);
            }
        }catch(FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
