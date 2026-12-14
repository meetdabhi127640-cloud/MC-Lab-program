import java.util.Scanner;

public class NumberListAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0;
        int evenCount = 0;

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
            sum = sum + numbers[i];

            if (numbers[i] % 2 == 0) {
                evenCount++;
            }
        }

        int maximum = numbers[0];
        int minimum = numbers[0];

        for (int i = 1; i < 10; i++) {
            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }

            if (numbers[i] < minimum) {
                minimum = numbers[i];
            }
        }

        double average = sum / 10.0;

        System.out.println("\n----- Number Analysis -----");
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Maximum = " + maximum);
        System.out.println("Minimum = " + minimum);
        System.out.println("Even Numbers = " + evenCount);

        sc.close();
    }
}