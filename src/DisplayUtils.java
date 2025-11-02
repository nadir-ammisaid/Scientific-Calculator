import java.util.Scanner;

public class DisplayUtils {

    public void showMenu() {
        System.out.println("\n--- Scientific Calculator Menu ---");
        System.out.println("1. Add multiple numbers");
        System.out.println("2. Calculate factorial");
        System.out.println("3. Check if number is prime");
        System.out.println("4. Display multiplication table");
        System.out.println("5. Calculate power");
        System.out.println("6. Basic operations (+, -, *, /)");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    public void displayMultiplicationTable(Scanner scanner) {
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        System.out.println("\nMultiplication table for " + number + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " x " + number + " = " + (i * number));
        }
    }

    public void showWelcomeMessage() {
        System.out.println("Welcome to Scientific Calculator");
    }

    public void showGoodbyeMessage() {
        System.out.println("Goodbye!");
    }

    public void showInvalidChoiceMessage() {
        System.out.println("Invalid choice. Please try again.");
    }
}