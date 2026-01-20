import java.util.Scanner;

public class ModularCalculator {

    /**
     * Adds two integers
     */
    static int add(int a, int b) {
        return a + b;
    }

    /**
     * Adds two double values (Method Overloading)
     */
    static double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts two numbers
     */
    static int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two numbers
     */
    static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides two numbers with exception handling
     */
    static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return (double) a / b;
    }

    /**
     * Utility method to demonstrate pass-by-value
     */
    static void modifyValue(int x) {
        x = x + 10;
        System.out.println("Inside method, value = " + x);
    }

    /**
     * Displays calculator menu
     */
    static void showMenu() {
        System.out.println("\n--- Modular Calculator ---");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            showMenu();
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Calculator Closed.");
                break;
            }

            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();
            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Result: " + add(num1, num2));
                        break;
                    case 2:
                        System.out.println("Result: " + subtract(num1, num2));
                        break;
                    case 3:
                        System.out.println("Result: " + multiply(num1, num2));
                        break;
                    case 4:
                        System.out.println("Result: " + divide(num1, num2));
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }

            // Pass-by-value demonstration
            int value = 20;
            System.out.println("\nBefore method call, value = " + value);
            modifyValue(value);
            System.out.println("After method call, value = " + value);
        }

        sc.close();
    }
}
