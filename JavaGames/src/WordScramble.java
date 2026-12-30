import java.util.ArrayList;
import java.util.Collections;

public class WordScramble {
    public static void main(String[] args) {
        String[] words = {"garden", "planet", "bridge", "pencil", "silver", "window"};
        ArrayList<String> order = new ArrayList<>(java.util.Arrays.asList(words));
        Collections.shuffle(order);
        int score = 0;
        for (String word : order) {
            ArrayList<Character> letters = new ArrayList<>();
            for (char c : word.toCharArray()) letters.add(c);
            String scrambled;
            do {
                Collections.shuffle(letters);
                StringBuilder s = new StringBuilder();
                for (char c : letters) s.append(c);
                scrambled = s.toString();
            } while (scrambled.equals(word));
            String answer = Console.line("Unscramble " + scrambled + ": ");
            if (word.equalsIgnoreCase(answer)) { score++; System.out.println("Correct."); }
            else System.out.println("Word: " + word);
        }
        System.out.println("Score: " + score + "/" + words.length);
    }
}
