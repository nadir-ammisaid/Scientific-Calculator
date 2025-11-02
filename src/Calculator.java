import java.util.Scanner;

public class Calculator {

    private Scanner scanner;
    private MathOperations mathOps;
    private BasicOperations basicOps;
    private DisplayUtils display;

    public Calculator() {
        scanner = new Scanner(System.in);
        mathOps = new MathOperations();
        basicOps = new BasicOperations();
        display = new DisplayUtils();
    }

    public void start() {
        boolean running = true;

        display.showWelcomeMessage();

        while (running) {
            display.showMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    mathOps.addNumbers(scanner);
                    break;
                case 2:
                    mathOps.calculateFactorial(scanner);
                    break;
                case 3:
                    mathOps.checkPrimeNumber(scanner);
                    break;
                case 4:
                    display.displayMultiplicationTable(scanner);
                    break;
                case 5:
                    mathOps.calculatePower(scanner);
                    break;
                case 6:
                    basicOps.performBasicOperations(scanner);
                    break;
                case 0:
                    running = false;
                    display.showGoodbyeMessage();
                    break;
                default:
                    display.showInvalidChoiceMessage();
            }

            if (running) {
                System.out.println();
            }
        }

        scanner.close();
    }
}