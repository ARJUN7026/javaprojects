import java.util.Scanner;

/**
 * A simple command-line calculator for the four basic arithmetic operations.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Simple Java Calculator ===");
        System.out.print("Enter the first number: ");
        double firstNumber = readNumber(scanner);

        System.out.print("Choose an operation (+, -, *, /): ");
        String operation = scanner.next().trim();

        System.out.print("Enter the second number: ");
        double secondNumber = readNumber(scanner);

        double result;
        switch (operation) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber == 0) {
                    System.out.println("Error: You cannot divide by zero.");
                    scanner.close();
                    return;
                }
                result = firstNumber / secondNumber;
                break;
            default:
                System.out.println("Error: Please choose +, -, * or /.");
                scanner.close();
                return;
        }

        System.out.printf("Result: %.2f %s %.2f = %.2f%n",
                firstNumber, operation, secondNumber, result);
        scanner.close();
    }

    private static double readNumber(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
