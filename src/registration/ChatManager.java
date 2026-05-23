/**
 * STUDENT NAME:   [Insert Your Name Here]
 * STUDENT NUMBER: [Insert Your Student Number Here]
 * MODULE CODE:    PROG5121
 * ASSIGNMENT:     POE Part 2
 * DESCRIPTION:    Attributed ChatManager running core flow validation loops.
 */

package registration;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class ChatManager {
    
    private int totalMessagesAllowed;
    private final Scanner scanner;
    
    public ChatManager() {
        this.scanner = new Scanner(System.in);
    }
    
    public void startChatSession() {
        System.out.println("Welcome to QuickChat.");
        
        System.out.print("Enter the number of messages you wish to enter during this session: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a positive integer: ");
            scanner.next();
        }
        this.totalMessagesAllowed = scanner.nextInt();
        scanner.nextLine(); 
        
        int choice = 0;
        while (choice != 3) {
            displayMenu();
            System.out.print("Select an option (1-3): ");
            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); 
                handleMenuChoice(choice);
            } else {
                System.out.println("Invalid selection. Please enter 1, 2, or 3.");
                scanner.next(); 
            }
        }
    }
    
    private void displayMenu() {
        System.out.println("\nPlease choose one of the following features from the numeric menu:");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
    }
    
    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                enterMessageCreationMode();
                break;
                
            case 2:
                System.out.println("Coming Soon.");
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

    private void enterMessageCreationMode() {
        System.out.println("\n--- Entering Message Creation Mode ---");
        
        Message lastCreatedMessage = null;
        
        for (int i = 0; i < totalMessagesAllowed; i++) {
            int displayIndex = i + 1;
            System.out.println("\n--- Capturing Details for Message (" + displayIndex + " of " + totalMessagesAllowed + ") ---");
            
            // 1. Capture & Validate Recipient
            String recipient = "";
            String recipientValidation = "";
            while (true) {
                System.out.print("Enter Recipient Phone (Starts with '+' or '00'): ");
                recipient = scanner.nextLine().trim();
                
                Message tempMsg = new Message(i, recipient, "");
                recipientValidation = tempMsg.checkRecipientCell();
                System.out.println(recipientValidation);
                
                if (recipientValidation.contains("successfully captured")) {
                    break;
                }
            }
            
            // 2. Capture & Validate Message Content
            String text = "";
            String textValidation = "";
            while (true) {
                System.out.print("Enter Message Content (max 250 characters): ");
                text = scanner.nextLine();
                
                textValidation = Message.checkMessageLengthResult(text);
                System.out.println(textValidation);
                
                if (textValidation.equals("Message ready to send.")) {
                    break;
                }
            }
            
            // 3. Create clean Message entity with accurate 0-based sequence counter
            Message currentMsg = new Message(i, recipient, text);
            lastCreatedMessage = currentMsg;
            
            System.out.println("Message ID generated: " + currentMsg.getUniqueMessageID());
            
            // 4. Prompt user to select destination action
            System.out.println("\nOptions for handling this message:");
            System.out.println("1) Send Message");
            System.out.println("2) Disregard Message");
            System.out.println("3) Store Message to send later");
            System.out.print("Choose action (1-3): ");
            
            int actionChoice = 0;
            while (true) {
                if (scanner.hasNextInt()) {
                    actionChoice = scanner.nextInt();
                    scanner.nextLine(); 
                    if (actionChoice >= 1 && actionChoice <= 3) {
                        break;
                    }
                } else {
                    scanner.next(); 
                }
                System.out.print("Invalid choice. Enter 1, 2, or 3: ");
            }
            
            String outputStatus = currentMsg.SentMessage(actionChoice);
            System.out.println("Status: " + outputStatus);
            
            // Rubric Order: Message ID, Message Hash, Recipient, Message
            if (actionChoice == 1) {
                String messageDetails = "Message ID: " + currentMsg.getUniqueMessageID() + "\n"
                        + "Message Hash: " + currentMsg.createMessageHash() + "\n"
                        + "Recipient: " + currentMsg.getRecipientPhone() + "\n"
                        + "Message: " + currentMsg.getMessageText();
                
                JOptionPane.showMessageDialog(null, messageDetails, "Message Sent Successfully", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        if (lastCreatedMessage != null) {
            System.out.println("\n=================================");
            System.out.println("Total messages sent in this session: " + lastCreatedMessage.returnTotalMessagess());
            System.out.println("=================================");
        }
    }
}