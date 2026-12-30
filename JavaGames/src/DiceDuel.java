public class DiceDuel {
    public static void main(String[] args) {
        int wins = 0, losses = 0;
        for (int round = 1; round <= 5; round++) {
            Console.line("Press Enter to roll round " + round + ": ");
            int a = 1 + Console.roll(6), b = 1 + Console.roll(6);
            System.out.println("You: " + a + "  Computer: " + b);
            if (a > b) wins++;
            else if (a < b) losses++;
            System.out.println(a == b ? "Tie." : a > b ? "Round won!" : "Round lost.");
        }
        System.out.println("Final score " + wins + " - " + losses);
        System.out.println(wins == losses ? "Draw!" : wins > losses ? "You win!" : "Computer wins!");
    }
}
