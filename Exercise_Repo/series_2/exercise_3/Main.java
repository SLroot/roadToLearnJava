import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter username: ");
        String userName = scanner.nextLine();

        if (userName.equals("alex")) {
            System.out.println("Enter password: ");
            String passwod = scanner.nextLine();
            if (passwod.equals("sunshine")) {
                System.out.println("You have successfully logged in!");
            } else {
                System.out.println("Incorrect username or password!");
            }
        } else if (userName.equals("emma")) {
            System.out.println("Enter password: ");
            String password = scanner.nextLine();
            if (password.equals("haskell")) {
                System.out.println("You have successfully logged in!");
            } else {
                System.out.println("Incorrect username or password!");
            }
        } else {
            System.out.println("Incorrect username or password");
        }

    }
}

