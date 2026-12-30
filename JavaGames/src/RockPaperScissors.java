public class RockPaperScissors {
    public static void main(String[] args) {
        String[] moves = {"Rock", "Paper", "Scissors"};
        int player = 0, cpu = 0;
        while (player < 3 && cpu < 3) {
            int a = Console.number("1 Rock, 2 Paper, 3 Scissors: ", 1, 3) - 1;
            int b = Console.roll(3);
            System.out.println("Computer: " + moves[b]);
            int result = (a - b + 3) % 3;
            if (result == 0) System.out.println("Tie.");
            else if (result == 1) { player++; System.out.println("You win the round."); }
            else { cpu++; System.out.println("Computer wins the round."); }
            System.out.println("Score " + player + " - " + cpu);
        }
        System.out.println(player == 3 ? "You win the match!" : "Computer wins the match.");
    }
}
