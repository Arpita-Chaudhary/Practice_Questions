import java.util.Scanner;

public class Ques19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking number as input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int originalNum = num;
        int reversedNum = 0;

        // Reversing the number
        while (num != 0) {
            int digit = num % 10;
            reversedNum = reversedNum * 10 + digit;
            num /= 10;
        }

        // Checking if original number and reversed number are the same
        if (originalNum == reversedNum) {
            System.out.println(originalNum + " is a palindrome.");
        } else {
            System.out.println(originalNum + " is not a palindrome.");
        }

    }
}
