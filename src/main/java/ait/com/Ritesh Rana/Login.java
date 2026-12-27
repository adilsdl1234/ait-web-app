import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        // Store valid credentials (username -> password)
        Map<String, String> users = new HashMap<>();
        users.put("admin", "admin123");
        users.put("student", "java2026");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        // Validate credentials
        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Login successful! Welcome, " + username + ".");
        } else {
            System.out.println("Invalid username or password.");
        }

        scanner.close();
    }
}
git