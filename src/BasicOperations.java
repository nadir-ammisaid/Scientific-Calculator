import java.util.Scanner;

public class BasicOperations {

    public void performBasicOperations(Scanner scanner) {
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter operator (+, -, *, /): ");
        String operator = scanner.next();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        int result = 0;
        boolean validOperation = true;

        if (operator.equals("+")) {
            result = num1 + num2;
        } else if (operator.equals("-")) {
            result = num1 - num2;
        } else if (operator.equals("*")) {
            result = num1 * num2;
        } else if (operator.equals("/")) {
            if (num2 == 0) {
                System.out.println("Error: Division by zero!");
                validOperation = false;
            } else {
                result = num1 / num2;
            }
        } else {
            System.out.println("Invalid operator!");
            validOperation = false;
        }

        if (validOperation) {
            System.out.println(num1 + " " + operator + " " + num2 + " = " + result);
        }
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return (double) a / b;
    }
}