import java.util.Scanner;

/**
 * Modular Calculator Program
 * Demonstrates method design, overloading, exception handling,
 * pass-by-value behavior, and modular coding.
 */
public class ModularCalculator {

    /** Adds two integers */
    public static int add(int a, int b) {
        return a + b;
    }

    /** Adds two double values (method overloading) */
    public static double add(double a, double b) {
        return a + b;
    }

    /** Subtracts two numbers */
    public static double subtract(double a, double b) {
        return a - b;
    }

    /** Multiplies two numbers */
    public static double multiply(double a, double b) {
        return a * b;
    }

    /** Divides two numbers with exception handling */
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero not allowed");
        }
        return a / b;
    }

    /** Demonstrates pass-by-value in Java */
    public static void passByValueDemo(int value) {
        value = value + 10;
        System.out.println("Inside method value = " + value);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Independent testing of methods
        System.out.println("Testing methods independently:");
        System.out.println("Add int: " + add(5, 3));
        System.out.println("Add double: " + add(5.5, 2.5));
        System.out.println("Subtract: " + subtract(10, 4));
        System.out.println("Multiply: " + multiply(6, 3));

        try {
            System.out.println("Divide: " + divide(10, 2));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        // Pass-by-value demo
        int original = 20;
        System.out.println("\nBefore method call value = " + original);
        passByValueDemo(original);
        System.out.println("After method call value = " + original);

        // Interactive calculator
        boolean running = true;

        while (running) {
            System.out.print("\nEnter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter operation (+, -, *, /) or q to quit: ");
            String op = scanner.nextLine();

            if (op.equalsIgnoreCase("q")) {
                running = false;
                break;
            }

            try {
                double result;

                switch (op) {
                    case "+":
                        result = add(num1, num2);
                        break;
                    case "-":
                        result = subtract(num1, num2);
                        break;
                    case "*":
                        result = multiply(num1, num2);
                        break;
                    case "/":
                        result = divide(num1, num2);
                        break;
                    default:
                        System.out.println("Invalid operation!");
                        continue;
                }

                System.out.println("Result = " + result);

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Calculator exited.");
    }
}
