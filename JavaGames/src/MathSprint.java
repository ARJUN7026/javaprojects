public class MathSprint {
    public static void main(String[] args) {
        int score = 0;
        System.out.println("Solve 10 arithmetic questions.");
        for (int i = 1; i <= 10; i++) {
            int a = 1 + Console.roll(12), b = 1 + Console.roll(12);
            int op = Console.roll(3);
            int result = op == 0 ? a + b : op == 1 ? a - b : a * b;
            String symbol = op == 0 ? "+" : op == 1 ? "-" : "*";
            int answer = Console.number(i + ". " + a + " " + symbol + " " + b + " = ", -200, 200);
            if (answer == result) { score++; System.out.println("Correct."); }
            else System.out.println("Answer: " + result);
        }
        System.out.println("Score: " + score + "/10");
    }
}
