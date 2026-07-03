import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CharFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        LinkedHashMap<Character, Integer> freq = calculateFrequency(text);
        displayFrequency(freq);
    }

    static LinkedHashMap<Character, Integer> calculateFrequency(String text) {
        LinkedHashMap<Character, Integer> frequencies = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            if (c != ' ') {
                frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
            }
        }
        return frequencies;
    }

    static void displayFrequency(LinkedHashMap<Character, Integer> frequencies) {
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}