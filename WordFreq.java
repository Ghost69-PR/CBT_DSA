import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class WordFreq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        String[] words = line.trim().split("\\s+");
        TreeMap<String, Integer> freq = new TreeMap<>();
        for (String w : words) {
            if (w.isEmpty()) continue;
            String lower = w.toLowerCase();
            freq.put(lower, freq.getOrDefault(lower, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}