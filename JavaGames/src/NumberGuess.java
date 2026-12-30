public class NumberGuess {
    public static void main(String[] args) {
        int secret = 1 + Console.roll(100);
        System.out.println("Guess the number from 1 to 100. You have 7 tries.");
        for (int turn = 1; turn <= 7; turn++) {
            int guess = Console.number("Guess " + turn + ": ", 1, 100);
            if (guess == secret) {
                System.out.println("Correct in " + turn + " tries!");
                return;
            }
            System.out.println(guess < secret ? "Too low." : "Too high.");
        }
        System.out.println("The number was " + secret + ".");
    }
}
