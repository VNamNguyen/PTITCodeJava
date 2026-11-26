import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class J07005 {
    public static void main(String[] args) {
        int[] count = new int[1005]; 
        
        try {
            DataInputStream dis = new DataInputStream(new FileInputStream("DATA.IN"));
            for (int i = 0; i < 100000; i++) {
                int num = dis.readInt(); 
                count[num]++;
            }
            
            dis.close(); 
            
        } catch (IOException e) {
            e.printStackTrace();
        }

        // In kết quả
        for (int i = 0; i < 1000; i++) {
            if (count[i] > 0) {
                System.out.println(i + " " + count[i]);
            }
        }
    }
}