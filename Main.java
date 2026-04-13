import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            Login login = new Login();
            
            System.out.println("=== Registration ===");
            
            System.out.print("Enter first name: ");
            String name = input.nextLine();
            
            System.out.print("Enter last name: ");
            String surname = input.nextLine();
            
            System.out.print("Enter username: ");
            String username = input.nextLine();
            
            System.out.print("Enter password: ");
            String password = input.nextLine();
            
            System.out.print("Enter phone number (+27...): ");
            String phone = input.nextLine();
            
            String result = login.registerUser(username, password, phone, name, surname);
            System.out.println(result);
            
            if (result.equals("User registered successfully.")) {
                
                System.out.println("\n=== Login ===");
                
                System.out.print("Enter username: ");
                String loginUser = input.nextLine();
                
                System.out.print("Enter password: ");
                String loginPass = input.nextLine();
                
                System.out.println(login.returnLoginStatus(loginUser, loginPass));
            }
        }
    }
}