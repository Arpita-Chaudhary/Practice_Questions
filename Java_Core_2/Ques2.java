import java.util.Scanner;

public class Ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking two numbers as input
        System.out.print("Enter first number : ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number : ");
        double num2 = sc.nextDouble();

        // Calculating sum, difference, product, and quotient
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient;

        // Handling division by zero
        if (num2 != 0) {
            quotient = num1 / num2;
            System.out.println("Quotient: " + quotient);
        } else {
            System.out.println("Quotient: Division by zero is undefined.");
        }

        // Printing results
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);

    }
}
