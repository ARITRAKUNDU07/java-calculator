package calculatorassignment.java;
import java.util.Scanner;

public class UserInterface {
    
    Scanner sc = new Scanner(System.in);
    Calculator calc = new Calculator();

    public void performAddition() {
        System.out.println("\nChoose addition type:");
        System.out.println("1. int + int");
        System.out.println("2. double + double");
        System.out.println("3. int + int + int");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter first int: ");
                int a = sc.nextInt();
                System.out.print("Enter second int: ");
                int b = sc.nextInt();
                System.out.println("Result: " + calc.add(a, b));
            }
            case 2 -> {
                System.out.print("Enter first double: ");
                double a = sc.nextDouble();
                System.out.print("Enter second double: ");
                double b = sc.nextDouble();
                System.out.println("Result: " + calc.add(a, b));
            }
            case 3 -> {
                System.out.print("Enter first int: ");
                int a = sc.nextInt();
                System.out.print("Enter second int: ");
                int b = sc.nextInt();
                System.out.print("Enter third int: ");
                int c = sc.nextInt();
                System.out.println("Result: " + calc.add(a, b, c));
            }
            default -> System.out.println("Invalid choice.");
        }
    }

    public void performSubtraction() {
        System.out.print("\nEnter first int: ");
        int a = sc.nextInt();
        System.out.print("Enter second int: ");
        int b = sc.nextInt();
        System.out.println("Result: " + calc.subtract(a, b));
    }

    public void performMultiplication() {
        System.out.print("\nEnter first double: ");
        double a = sc.nextDouble();
        System.out.print("Enter second double: ");
        double b = sc.nextDouble();
        System.out.println("Result: " + calc.multiply(a, b));
    }

    public void performDivision() {
        System.out.print("\nEnter numerator (int): ");
        int a = sc.nextInt();
        System.out.print("Enter denominator (int): ");
        int b = sc.nextInt();
        try {
            System.out.println("Result: " + calc.divide(a, b));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void mainMenu() {
        int choice;
        do {
            System.out.println("\nWelcome to the Calculator Application!");
            System.out.println("1. Add Numbers");
            System.out.println("2. Subtract Numbers");
            System.out.println("3. Multiply Numbers");
            System.out.println("4. Divide Numbers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> performAddition();
                case 2 -> performSubtraction();
                case 3 -> performMultiplication();
                case 4 -> performDivision();
                case 5 -> System.out.println("Thank you for using the calculator!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);
    }

    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.mainMenu();
    }
}
    

