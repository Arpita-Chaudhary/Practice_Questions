import java.util.Scanner;

public class Ques11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking number as input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Printing multiplication table using for loop
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        
    }
}
