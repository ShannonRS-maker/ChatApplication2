package chatapplication;

import java.util.Scanner;
import registration.UserRegistration;
import login.LoginAuthenticator;
import registration.ChatManager;
import registration.Message;

public class ChatApplication {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserRegistration registration = new UserRegistration();
        
        // Registration Block
        System.out.println("=== REGISTRATION ===");
        System.out.print("Enter username (must contain _ and be max 5 chars): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password (8+ chars, uppercase, lowercase, digit, special char): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter phone number (10 digits or XXX-XXX-XXXX): ");
        String phone = scanner.nextLine();
        
        String regResult = registration.registerUser(username, password, phone);
        System.out.println(regResult);
        
        if (!regResult.equals("The user has been registered successfully.")) {
            scanner.close();
            return;
        }

        // Login Block
        System.out.println("\n=== LOGIN ===");
        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();
        
        LoginAuthenticator authenticator = new LoginAuthenticator(username, password);
        String loginResult = authenticator.authenticate(loginUsername, loginPassword);
        System.out.println(loginResult);
        
        // Requirement: Launch Chat Session only if login validation succeeds
        if (authenticator.isValidLogin(loginUsername, loginPassword)) {
            // STEP 5.1: Automatically load stored messages from file before displaying menus
            Message.loadStoredMessages();
            
            ChatManager chatManager = new ChatManager();
            chatManager.startChatSession();
        }
        
        scanner.close();
    }
}