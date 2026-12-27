import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        // Predefined credentials
        String validUsername = "admin";
        String validPassword = "password123";

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter username: ");
        String inputUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String inputPassword = scanner.nextLine();

        // Check if credentials matchgit
        if (inputUsername.equalsIgnoreCase(validUsername) && inputPassword.equals(validPassword)) {
            System.out.println("Login successful! Welcome, " + inputUsername + ".");
        } else {
            System.out.println("Invalid username or password. Please try again.");
        }

        scanner.close();
    }
}
