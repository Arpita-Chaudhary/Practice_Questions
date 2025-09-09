import java.util.Scanner;

public class Ques18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking string input
        System.out.print("Enter a string : ");
        String input = sc.nextLine();

        // Printing characters one by one until space is found
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ' ') {
                break;  // Stop when space is found
            }
            System.out.print(input.charAt(i));
        }

        
    }
}
