import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HELLOFILE {
    public static void main(String Args[]) throws FileNotFoundException{
        File file = new File("Hello.txt");
        Scanner sc = new Scanner(file);
        while(sc.hasNextLine()) {
            String s = sc.nextLine();
            System.out.println(s);
        }
        sc.close();
    }
}
