import java.util.Scanner;

public class Ques9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking a character input
        System.out.print("Enter a character: ");
        char ch = scanner.next().toLowerCase().charAt(0);

        // Checking if the character is vowel or consonant using switch
        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(ch + " is a vowel.");
                break;
            default:
                // Checking if the character is a letter
                if (ch >= 'a' && ch <= 'z') {
                    System.out.println(ch + " is a consonant.");
                } else {
                    System.out.println(ch + " is not an alphabet.");
                }
        }

        
    }
}
