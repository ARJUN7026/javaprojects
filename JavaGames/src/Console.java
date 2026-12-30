import java.util.Scanner;

final class Console {
    static final Scanner IN = new Scanner(System.in);
    static int number(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!IN.hasNextLine()) throw new IllegalStateException("Input ended");
            try {
                int n = Integer.parseInt(IN.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }
    static String line(String prompt) {
        System.out.print(prompt);
        if (!IN.hasNextLine()) throw new IllegalStateException("Input ended");
        return IN.nextLine().trim();
    }
    static int roll(int bound) { return java.util.concurrent.ThreadLocalRandom.current().nextInt(bound); }
}
