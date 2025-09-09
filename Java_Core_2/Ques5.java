import java.util.Scanner;

public class Ques5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking number as input
        System.out.print("Enter a number : ");
        int number = sc.nextInt();

        // Calculating square and cube using * operator
        int square = number * number;
        int cube = number * number * number;

        // Printing the results
        System.out.println("Square of " + number + " is: " + square);
        System.out.println("Cube of " + number + " is: " + cube);

        
    }
}
