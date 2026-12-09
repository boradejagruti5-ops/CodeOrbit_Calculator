
import java.util.Scanner;

public class Main {

    // Method 1: Display Calculator Menu
    static void displayMenu() {
        System.out.println("\n----------- CALCULATOR -----------");
        System.out.println("1 - Addition");
        System.out.println("2 - Subtraction");
        System.out.println("3 - Multiplication");
        System.out.println("4 - Division");
        System.out.println("5 - Exit");
    }

    // Method 2: Read and Validate Numbers
    static double readNumber(Scanner sc, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            }

            System.out.println("Invalid input! Please enter a valid number.");
            sc.next(); // Discard invalid input
        }
    }

    // Method 3: Perform Arithmetic Operations
    static double calculate(double n1, double n2, int choice) {

        switch (choice) {

            case 1:
                return n1 + n2;

            case 2:
                return n1 - n2;

            case 3:
                return n1 * n2;

            case 4:
                if (n2 == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return n1 / n2;

            default:
                throw new IllegalArgumentException("Invalid choice");
        }
    }

    // Method 4: Main Method
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        while (true) {

            // Display Calculator Menu
            displayMenu();

            // Validate Menu Choice
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            // Exit Calculator
            if (choice == 5) {
                System.out.println("Thank you for using this Calculator.");
                break;
            }

            // Validate Choice
            if (choice < 1 || choice > 4) {
                System.out.println("Invalid choice! Please select 1 to 5.");
                continue;
            }

            // Read Two Numbers
            double n1 = readNumber(sc, "Enter first number: ");
            double n2 = readNumber(sc, "Enter second number: ");

            // Calculate and Display Result
            try {

                double result = calculate(n1, n2, choice);

                System.out.printf("Result: %.2f%n", result);

            } catch (ArithmeticException e) {

                System.out.println("Error: " + e.getMessage());

            }
        }

        // Close Scanner
        sc.close();
    }
}
