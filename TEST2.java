import java.io.*;
import java.util.Scanner;
import java.util.TreeSet;

class WordSet {
    private TreeSet<String> set;

    public WordSet(String fileName) throws FileNotFoundException {
        set = new TreeSet<>();
        Scanner sc = new Scanner(new File(fileName));
        while (sc.hasNext()) {
            set.add(sc.next().toLowerCase());
        }
        sc.close();
    }

    public String union(WordSet other) {
        TreeSet<String> res = new TreeSet<>(this.set);
        res.addAll(other.set);
        StringBuilder sb = new StringBuilder();
        for (String word : res) {
            sb.append(word).append(" ");
        }
        return sb.toString().trim();
    }
    public String intersection(WordSet other) {
        TreeSet<String> res = new TreeSet<>();
        for (String word : this.set) {
            if (other.set.contains(word)) {
                res.add(word);
            }
        }
        
        // Chuyển kết quả sang chuỗi
        StringBuilder sb = new StringBuilder();
        for (String word : res) {
            sb.append(word).append(" ");
        }
        return sb.toString().trim();
    }
}

public class TEST2 {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}