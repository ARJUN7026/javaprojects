public class NimGame {
    public static void main(String[] args) {
        int stones = 21;
        System.out.println("Take 1 to 3 stones. Whoever takes the last stone wins.");
        while (stones > 0) {
            System.out.println("Stones left: " + stones);
            stones -= Console.number("Your move: ", 1, Math.min(3, stones));
            if (stones == 0) { System.out.println("You win!"); return; }
            int take = 1 + Console.roll(Math.min(3, stones));
            stones -= take;
            System.out.println("Computer takes " + take + ".");
            if (stones == 0) { System.out.println("Computer wins!"); return; }
        }
    }
}
