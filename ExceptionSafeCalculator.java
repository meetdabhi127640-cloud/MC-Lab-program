import java.util.Scanner;

public class ExceptionSafeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            double result;

            switch (operator) {

                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    if (num2 == 0) {
                        throw new ArithmeticException(
                            "Cannot divide by zero."
                        );
                    }

                    result = num1 / num2;
                    break;

                default:
                    throw new IllegalArgumentException(
                        "Invalid operator."
                    );
            }

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Invalid Input.");

        } finally {

            System.out.println("Calculator Program Completed.");
            sc.close();
        }
    }
}