import java.util.Scanner;

public class Ques7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking marks as input
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        // Determining the grade
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 70) {
            System.out.println("Grade: B");
        } else if (marks >= 45) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Fail");
        }

    }
}
