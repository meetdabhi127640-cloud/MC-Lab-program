import java.util.Scanner;

public class SimpleCalculator {

    static double calculate(double num1, double num2, char operator) {
        switch (operator) {
            case '+':
                return num1 + num2;

            case '-':
                return num1 - num2;

            case '*':
                return num1 * num2;

            case '/':
                return num1 / num2;

            default:
                return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        if (operator == '/' && num2 == 0) {
            System.out.println("Cannot divide by zero.");
        } else {
            double result = calculate(num1, num2, operator);
            System.out.println("Result = " + result);
        }

        sc.close();
    }
}