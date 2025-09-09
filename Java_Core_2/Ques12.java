import java.util.Scanner;

public class Ques12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking number as input
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        int sum = 0;
        int temp = num;

        // Calculating sum of digits using while loop
        while (temp != 0) {
            sum += temp % 10;  // Add last digit to sum
            temp /= 10;        // Remove last digit
        }

        // Printing the sum of digits
        System.out.println("Sum of digits of " + num + " is: " + sum);

    }
}
