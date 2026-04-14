import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Password Strength Checker ===");
            System.out.print("Enter your password (or type 'exit' to quit): ");
            String password = sc.nextLine();

            if (password.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            checkStrength(password);
        }

        sc.close();
    }

    public static void checkStrength(String password) {

        int score = 0;

        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean hasSymbol = password.matches(".*[!@#$%^&*()].*");
        boolean isLongEnough = password.length() >= 8;

        if (isLongEnough) score++;
        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSymbol) score++;

        System.out.println("\n--- Password Analysis ---");

        if (!isLongEnough)
            System.out.println(" Password must be at least 8 characters");

        if (!hasUpper)
            System.out.println(" Add uppercase letters (A-Z)");

        if (!hasLower)
            System.out.println(" Add lowercase letters (a-z)");

        if (!hasDigit)
            System.out.println(" Add numbers (0-9)");

        if (!hasSymbol)
            System.out.println(" Add special characters (!@#$...)");

        System.out.println("\nScore: " + score + "/5");

        if (score <= 2) {
            System.out.println("Result: Weak Password");
        } else if (score == 3 || score == 4) {
            System.out.println("Result: Medium Password");
        } else {
            System.out.println("Result: Strong Password");
        }
    }
}