import java.util.Scanner; // Import Scanner class for user input

class Calculator {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in); // Create Scanner object

        // Taking first number
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        // Taking second number
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Taking operator input
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        int result = 0; // Variable to store result

        // Using switch case to perform operation
        switch(op) {
            case '+':
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;

            case '/':
                // Checking division by zero
                if(num2 == 0) {
                    System.out.println("Error: Cannot divide by zero");
                } else {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                }
                break;

            default:
                System.out.println("Invalid operator"); // If wrong symbol entered
        }

        sc.close(); // Close scanner
    }
}
