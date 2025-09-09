import java.util.Scanner;

public class Ques1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking user's name as input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Taking user's age as input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Printing the greeting message
        System.out.println("Hello! " + name + ", you are " + age + " years old.");

        
    }
}
