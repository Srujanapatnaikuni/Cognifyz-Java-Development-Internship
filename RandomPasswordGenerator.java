
import java.util.Scanner;
import java.security.SecureRandom;

public class RandomPasswordGenerator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*";

        String characters = "";

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        if (length <= 0) {
            System.out.println("Invalid password length.");
            sc.close();
            return;
        }

        System.out.print("Include lowercase letters? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            characters += lowercase;
        }

        System.out.print("Include uppercase letters? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            characters += uppercase;
        }

        System.out.print("Include numbers? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            characters += numbers;
        }

        System.out.print("Include special characters? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) {
            characters += special;
        }

        if (characters.isEmpty()) {
            System.out.println("Please select at least one character type.");
            sc.close();
            return;
        }

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }

        System.out.println("Generated Password: " + password);

        sc.close();
    }
}

