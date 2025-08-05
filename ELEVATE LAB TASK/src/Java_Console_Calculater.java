import java.util.Scanner;

public class Java_Console_Calculater {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double num1, num2, result;

        do {

            System.out.println("\nChoose an operation:");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

        
            System.out.print("Enter first number: ");
            num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            num2 = sc.nextDouble();

           
            if (choice == 1) {
                result = num1 + num2;
                System.out.println("Result: " + result);
            } else if (choice == 2) {
                result = num1 - num2;
                System.out.println("Result: " + result);
            } else if (choice == 3) {
                result = num1 * num2;
                System.out.println("Result: " + result);
            } else if (choice == 4) {
                if (num2 == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                }
            } else {
                System.out.println("Invalid choice.");
            }

        } while (true);

    }
}