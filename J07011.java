import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class J07011 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        if (!sc.hasNextLine()) return;
        
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, Integer> hm = new HashMap<>();

        while (n > 0 && sc.hasNextLine()) {
            String line = sc.nextLine().toLowerCase().replaceAll("[^a-z0-9]+", " ");
            
            String[] words = line.trim().split("\\s+");
            for (String word : words) {
                if (!word.isEmpty()) {
                    hm.put(word, hm.getOrDefault(word, 0) + 1);
                }
            }
            n--;
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(hm.entrySet());
        list.sort((a, b) -> {
            if (!a.getValue().equals(b.getValue())) {
                return b.getValue().compareTo(a.getValue());
            }
            return a.getKey().compareTo(b.getKey());
        });

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : list) {
            sb.append(entry.getKey()).append(" ").append(entry.getValue()).append("\n");
        }
        System.out.print(sb);

        sc.close();
    }
}