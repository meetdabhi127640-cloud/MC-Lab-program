import java.util.Scanner;

public class LoginValidation {

    static boolean validateLogin(String username, String password) {
        String correctUsername = "admin";
        String correctPassword = "1234";

        return username.equals(correctUsername)
                && password.equals(correctPassword);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (validateLogin(username, password)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Username or Password.");
        }

        sc.close();
    }
}