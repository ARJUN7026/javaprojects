import java.util.HashSet;
import java.util.Set;

public class Hangman {
    public static void main(String[] args) {
        String[] words = {"planet", "puzzle", "forest", "window", "silver", "garden"};
        String word = words[Console.roll(words.length)];
        Set<Character> guessed = new HashSet<>();
        int misses = 0;
        while (misses < 6) {
            StringBuilder mask = new StringBuilder();
            for (char c : word.toCharArray()) mask.append(guessed.contains(c) ? c : '_');
            System.out.println(mask + "  Misses: " + misses + "/6");
            if (mask.indexOf("_") < 0) { System.out.println("You won!"); return; }
            String input = Console.line("Letter: ").toLowerCase(java.util.Locale.ROOT);
            if (!input.matches("[a-z]")) { System.out.println("Enter one letter."); continue; }
            char c = input.charAt(0);
            if (!guessed.add(c)) { System.out.println("Already guessed."); continue; }
            if (word.indexOf(c) < 0) misses++;
        }
        System.out.println("The word was " + word + ".");
    }
}
