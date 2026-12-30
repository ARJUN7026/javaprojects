import java.util.ArrayList;
import java.util.List;

public class MemorySequence {
    public static void main(String[] args) {
        List<Integer> sequence = new ArrayList<>();
        System.out.println("Remember the numbers. Press Enter after each preview.");
        for (int level = 1; level <= 10; level++) {
            sequence.add(1 + Console.roll(4));
            System.out.println("Level " + level + ": " + sequence);
            Console.line("Press Enter to hide: ");
            for (int expected : sequence) {
                int answer = Console.number("Next number (1-4): ", 1, 4);
                if (answer != expected) {
                    System.out.println("Wrong. You reached level " + level + ".");
                    return;
                }
            }
            System.out.println("Correct!");
        }
        System.out.println("Memory champion!");
    }
}
