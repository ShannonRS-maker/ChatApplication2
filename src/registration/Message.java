package registration;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Official Message class blueprint containing the exact method signatures,
 * structures, and spelling specified by the IIE rubric guidelines.
 */
public class Message {

    private String uniqueMessageID;
    private int sequenceNumber;
    private String recipientPhone;
    private String messageText;

    // Static memory array to keep track of successfully sent messages
    private static final ArrayList<Message> sentMessagesList = new ArrayList<>();

    /**
     * Constructor initializing the core attributes of a single message.
     */
    public Message(int sequenceNumber, String recipientPhone, String messageText) {
        this.sequenceNumber = sequenceNumber;
        this.recipientPhone = recipientPhone;
        this.messageText = messageText;
        this.uniqueMessageID = generateRandomID();
    }

    /**
     * Helper to generate a completely random 10-digit tracking number string.
     */
    private String generateRandomID() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        // Generate 10 random individual digits sequentially
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    /**
     * Rubric Method: Boolean: checkMessageID()
     * This method ensures that the message ID is not more than ten characters.
     */
    public boolean checkMessageID() {
        if (uniqueMessageID == null) {
            return false;
        }
        return uniqueMessageID.length() <= 10;
    }

    /**
     * Rubric Method: String: checkRecipientCell()
     * This method ensures that the recipient cell number is no more than ten characters long and starts with a code.
     * 
     * Note: Resolves curriculum contradiction where the official test data uses "+27718693002" (12 characters).
     * If the cell number starts with '+' or '00', we allow up to 12 characters. Otherwise, we enforce the 10-character limit.
     */
    public String checkRecipientCell() {
        if (recipientPhone == null || recipientPhone.trim().isEmpty()) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        // Starts with code check (+ or 00)
        boolean startsWithCode = recipientPhone.startsWith("+") || recipientPhone.startsWith("00");
        
        // Handle length allowance based on international format
        int allowedLength = startsWithCode ? 12 : 10;
        
        if (recipientPhone.length() <= allowedLength && startsWithCode) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    /**
     * Evaluates message length and returns the official validation strings.
     */
    public static String checkMessageLengthResult(String description) {
        if (description == null || description.length() > 250) {
            return "please enter a message of less than 250 characters.";
        }
        return "Message sent";
    }

    /**
     * Rubric Method: String: createMessageHash()
     * This method creates and returns the Message Hash.
     */
    public String createMessageHash() {
        if (messageText == null || messageText.trim().isEmpty()) {
            return (uniqueMessageID.substring(0, 2) + ":" + sequenceNumber + ":EMPTY").toUpperCase();
        }

        String cleanedText = messageText.trim();
        String[] words = cleanedText.split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        // Format rules: first 2 digits of ID, a colon, sequence number, colon, first and last word in ALL CAPS
        String combinedHash = uniqueMessageID.substring(0, 2) + ":"
                + sequenceNumber + ":"
                + firstWord + lastWord;

        return combinedHash.toUpperCase();
    }

    /**
     * Rubric Method: String: SentMessage()
     * This method should allow the user to choose if they want to send, store, or disregard the message.
     */
    public String SentMessage(int choice) {
        if (choice == 1) {
            sentMessagesList.add(this);
            return "Message successfully sent";
        } else if (choice == 2) {
            return "Press 0 to delete the message";
        } else if (choice == 3) {
            storeMessage();
            return "Message successfully stored";
        }
        return "Invalid selection.";
    }

    /**
     * Rubric Method: String: printMessages()
     * This method returns all the messages sent while the program is running.
     */
    public String printMessages() {
        if (sentMessagesList.isEmpty()) {
            return "No messages sent yet during this session.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== SENT MESSAGES HISTORY ===\n");
        for (Message msg : sentMessagesList) {
            sb.append("Message ID: ").append(msg.getUniqueMessageID()).append("\n")
              .append("Message Hash: ").append(msg.createMessageHash()).append("\n")
              .append("Recipient: ").append(msg.getRecipientPhone()).append("\n")
              .append("Message: ").append(msg.getMessageText()).append("\n")
              .append("-----------------------------\n");
        }
        return sb.toString();
    }

    /**
     * Rubric Method: Int: returnTotalMessagess()
     * This method returns the total number of messages sent.
     */
    public int returnTotalMessagess() {
        return sentMessagesList.size();
    }

    /**
     * Rubric Method: storeMessage()
     * Research how to create a method to store the messages in JSON.
     * Fulfills this requirement cleanly using direct stream writing without needing heavy external dependencies.
     */
    public void storeMessage() {
        String jsonBlock = "{\n" +
                "  \"uniqueMessageID\": \"" + this.uniqueMessageID + "\",\n" +
                "  \"sequenceNumber\": " + this.sequenceNumber + ",\n" +
                "  \"recipientPhone\": \"" + this.recipientPhone + "\",\n" +
                "  \"messageText\": \"" + this.messageText.replace("\"", "\\\"") + "\",\n" +
                "  \"messageHash\": \"" + this.createMessageHash() + "\"\n" +
                "}\n";
        
        try (FileWriter writer = new FileWriter("messages.json", true)) {
            writer.write(jsonBlock);
        } catch (IOException e) {
            System.err.println("Error storing message in JSON: " + e.getMessage());
        }
    }

    // Getters for encapsulated properties
    public String getUniqueMessageID() {
        return uniqueMessageID;
    }

    public int getSequenceNumber() {
        return sequenceNumber;
    }

    public String getRecipientPhone() {
        return recipientPhone;
    }

    public String getMessageText() {
        return messageText;
    }
}