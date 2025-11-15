import java.util.*;

public class WordCounter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split("\\s+");
        System.out.println("Total Words: " + words.length);

        HashMap<String, Integer> freq = new HashMap<>();

        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        System.out.println("\nWord Frequencies:");
        for (String w : freq.keySet()) {
            System.out.println(w + ": " + freq.get(w));
        }
    }
}
