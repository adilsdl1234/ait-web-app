import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number: ");
        int num = scanner.nextInt();
        
        long factorial = 1;

        if (num < 0) {
            System.out.println("number not valid");
        } else {
            for (int i = 1; i <= num; i++) {
                factorial *= i; 
            }
            System.out.println(num + " this is Factorial  " + factorial);
        }
        
        scanner.close();
    }
}
