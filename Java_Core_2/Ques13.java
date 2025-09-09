import java.util.Scanner;

public class Ques13{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking number as input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int factorial = 1;
        int i = num;

        // Calculating factorial using do-while loop
        do {
            factorial *= i;
            i--;
        } while (i > 0);

        // Printing the factorial
        System.out.println("Factorial of " + num + " is: " + factorial);

        
    }
}
