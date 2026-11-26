import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.Set;

public class J03009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            
            Set<String> set1 = new TreeSet<>(Arrays.asList(s1.split("\\s+")));
            Set<String> set2 = new HashSet<>(Arrays.asList(s2.split("\\s+")));
            set1.removeAll(set2);
            
            for(String s : set1) {
                System.out.print(s + " ");
            }
            System.out.println();
        }
    }
}
