package registration;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * Handles Part 2 - Sending Messages, looping menu, routing choices, and saving.
 */
public class ChatManager {
    
    private int totalMessagesAllowed;
    private final Scanner scanner;
    
    public ChatManager() {
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Starts the Part 2 feature. This should only be called 
     * after a successful login status is achieved.
     */
    public void startChatSession() {
        // Requirement 2: Display exact welcome message
        System.out.println("Welcome to QuickChat.");
        
        // Requirement 5: Ask user how many messages they wish to enter
        System.out.print("Enter the number of messages you wish to enter during this session: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        this.totalMessagesAllowed = scanner.nextInt();
        scanner.nextLine(); // Clear scanner buffer
        
        // Requirement 4: Loop numeric menu until user chooses 'Quit' (Option 3)
        int choice = 0;
        while (choice != 3) {
            displayMenu();
            System.out.print("Select an option (1-3): ");
            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear scanner buffer
                handleMenuChoice(choice);
            } else {
                System.out.println("Invalid selection. Please enter 1, 2, or 3.");
                scanner.next(); // Clear invalid token
            }
        }
    }
    
    /**
     * Displays the exact numeric menu options.
     */
    private void displayMenu() {
        System.out.println("\nPlease choose one of the following features from the numeric menu:");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
    }
    
    /**
     * Directs the application based on the user's numeric choice.
     */
    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                enterMessageCreationMode();
                break;
                
            case 2:
                // Requirement 4b / 3b: Must display "Coming Soon." exactly
                System.out.println("Coming Soon.");
                
                // Construct a dummy Message object to print actual history
                Message temp = new Message(0, "", "");
                System.out.println(temp.printMessages());
                break;
                
            case 3:
                System.out.println("Exiting QuickChat. Goodbye!");
                break;
                
            default:
                System.out.println("Invalid selection. Please enter 1, 2, or 3.");
                break;
        }
    }

    /**
     * Captures and validates message inputs sequentially based on the set limit.
     */
    private void enterMessageCreationMode() {
        System.out.println("\n--- Entering Message Creation Mode ---");
        
        Message lastCreatedMessage = null;
        
        for (int i = 1; i <= totalMessagesAllowed; i++) {
            System.out.println("\n--- Capturing Details for Message " + i + " of " + totalMessagesAllowed + " ---");
            
            // 1. Input & Validate Recipient
            String recipient = "";
            String recipientValidation = "";
            while (true) {
                System.out.print("Enter Recipient Phone (Starts with '+' or '00'): ");
                recipient = scanner.nextLine().trim();
                
                // Validate cell configuration on an instance
                Message tempMsg = new Message(i, recipient, "");
                recipientValidation = tempMsg.checkRecipientCell();
                System.out.println(recipientValidation);
                
                if (recipientValidation.contains("successfully captured")) {
                    break;
                }
            }
            
            // 2. Input & Validate Message Text
            String text = "";
            String textValidation = "";
            while (true) {
                System.out.print("Enter Message Content (max 250 characters): ");
                text = scanner.nextLine();
                
                textValidation = Message.checkMessageLengthResult(text);
                System.out.println(textValidation);
                
                if (textValidation.equals("Message sent")) {
                    break;
                }
            }
            
            // Instantiate clean Message entity
            Message currentMsg = new Message(i, recipient, text);
            lastCreatedMessage = currentMsg;
            
            // 3. User selects action (Send, Disregard, Store)
            System.out.println("\nOptions for handling this message:");
            System.out.println("1) Send Message");
            System.out.println("2) Disregard Message");
            System.out.println("3) Store Message to send later");
            System.out.print("Choose action (1-3): ");
            
            int actionChoice = 0;
            while (true) {
                if (scanner.hasNextInt()) {
                    actionChoice = scanner.nextInt();
                    scanner.nextLine(); // Clear buffer
                    if (actionChoice >= 1 && actionChoice <= 3) {
                        break;
                    }
                } else {
                    scanner.next(); // Clear invalid token
                }
                System.out.print("Invalid choice. Enter 1, 2, or 3: ");
            }
            
            // Route message through rubric method
            String outputStatus = currentMsg.SentMessage(actionChoice);
            System.out.println("Status: " + outputStatus);
            
            // Requirement 7: Show message details in the exact requested order using JOptionPane
            if (actionChoice == 1) {
                String messageDetails = "Message ID: " + currentMsg.getUniqueMessageID() + "\n"
                        + "Message Hash: " + currentMsg.createMessageHash() + "\n"
                        + "Recipient: " + currentMsg.getRecipientPhone() + "\n"
                        + "Message: " + currentMsg.getMessageText();
                
                JOptionPane.showMessageDialog(null, messageDetails, "Message Sent Successfully", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        // Requirement 6: Display total accumulated sent messages at session end
        if (lastCreatedMessage != null) {
            System.out.println("\n=================================");
            System.out.println("Total messages sent in this session: " + lastCreatedMessage.returnTotalMessagess());
            System.out.println("=================================");
        }
    }
}