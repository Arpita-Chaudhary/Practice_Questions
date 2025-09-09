import java.util.Scanner;

public class Ques10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking integer input
        System.out.print("Enter an integer : ");
        int num = sc.nextInt();

        // Using ternary operator to check divisibility
        String result = (num % 3 == 0 && num % 5 == 0) ? 
                        num + " is divisible by both 3 and 5." : 
                        num + " is not divisible by both 3 and 5.";

        System.out.println(result);

       
    }
}
