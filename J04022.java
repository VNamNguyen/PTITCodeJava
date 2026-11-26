import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class WordSet {
    private Set<String> set;

    public WordSet(String line) {
        this.set = new TreeSet<>();
        String[] words = line.trim().toLowerCase().split("\\s+");
        for (String w : words) {
            if (!w.isEmpty()) {
                this.set.add(w);
            }
        }
    }

    public WordSet(Set<String> set) {
        this.set = set;
    }

    public WordSet union(WordSet other) {
        Set<String> res = new TreeSet<>(this.set);
        res.addAll(other.set);
        return new WordSet(res);
    }

    public WordSet intersection(WordSet other) {
        Set<String> res = new TreeSet<>(this.set);
        res.retainAll(other.set);
        return new WordSet(res);
    }

    @Override
    public String toString() {
        return String.join(" ", this.set);
    }
}

public class J04022 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}