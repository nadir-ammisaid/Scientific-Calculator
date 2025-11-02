import java.util.Scanner;

public class MathOperations {

    public void addNumbers(Scanner scanner) {
        System.out.print("How many numbers do you want to add? ");
        int count = scanner.nextInt();

        double sum = 0;
        System.out.println("Enter " + count + " numbers:");

        for (int i = 1; i <= count; i++) {
            System.out.print("Number " + i + ": ");
            sum += scanner.nextDouble();
        }

        System.out.println("Sum: " + sum);
    }

    public void calculateFactorial(Scanner scanner) {
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            return;
        }

        int factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println(number + "! = " + factorial);
    }

    public void checkPrimeNumber(Scanner scanner) {
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number <= 1) {
            System.out.println(number + " is not a prime number.");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
    }

    public void calculatePower(Scanner scanner) {
        System.out.print("Enter base number: ");
        int base = scanner.nextInt();
        System.out.print("Enter exponent (positive integer): ");
        int exponent = scanner.nextInt();

        if (exponent < 0) {
            System.out.println("Only positive exponents are supported.");
            return;
        }

        int result = 1;
        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        System.out.println(base + " ^ " + exponent + " = " + result);
    }
}