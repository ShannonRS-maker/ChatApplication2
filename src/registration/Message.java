/**
 * STUDENT NAME:   [Insert Your Name Here]
 * STUDENT NUMBER: [Insert Your Student Number Here]
 * MODULE CODE:    PROG5121
 * ASSIGNMENT:     POE Part 2
 * DESCRIPTION:    Attributed Message entity object containing message parsing,
 *                 validation, hashing, and direct JSON storage serialization.
 */

package registration;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Message {

    private String uniqueMessageID;
    private int sequenceNumber; // 0-based sequence counter for exact hashing matching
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
     * Generates a completely random 10-digit tracking number string.
     * Fulfills loop counter and string manipulation generation rules.
     */
    private String generateRandomID() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        // Generates exactly 10 random individual digits sequentially using a loop counter
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    /**
     * Package-private setter to allow injecting deterministic Message IDs 
     * during automated JUnit verification of hash algorithms.
     */
    public void setUniqueMessageID(String customID) {
        this.uniqueMessageID = customID;
    }

    /**
     * Rubric Method: Boolean: checkMessageID()
     */
    public boolean checkMessageID() {
        if (uniqueMessageID == null) {
            return false;
        }
        return uniqueMessageID.length() <= 10;
    }

    /**
     * Rubric Method: String: checkRecipientCell()
     * Ensures the cell number starts with '+' or '00' and length is valid (up to 12 chars).
     */
    public String checkRecipientCell() {
        if (recipientPhone == null || recipientPhone.trim().isEmpty()) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        boolean startsWithCode = recipientPhone.startsWith("+") || recipientPhone.startsWith("00");
        int allowedLength = startsWithCode ? 12 : 10;
        
        if (recipientPhone.length() <= allowedLength && startsWithCode) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    /**
     * Evaluates message length and returns the official validation strings.
     * Satisfies dynamic character count printing requirements.
     */
    public static String checkMessageLengthResult(String description) {
        if (description == null) {
            return "Message exceeds 250 characters by 0; please reduce the size.";
        }
        if (description.length() <= 250) {
            return "Message ready to send.";
        } else {
            int exceededCharacters = description.length() - 250;
            return "Message exceeds 250 characters by " + exceededCharacters + "; please reduce the size.";
        }
    }

    /**
     * Rubric Method: String: createMessageHash()
     * Creates the unique structural Message Hash in all capital letters.
     */
    public String createMessageHash() {
        if (messageText == null || messageText.trim().isEmpty()) {
            return (uniqueMessageID.substring(0, 2) + ":" + sequenceNumber + ":EMPTY").toUpperCase();
        }

        String cleanedText = messageText.trim();
        String[] words = cleanedText.split("\\s+");

        // Strip non-alphanumeric punctuation marks to match target output string exactly
        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");

        // Format: ID prefix (via substring), sequenceNumber, and parsed clean words
        String combinedHash = uniqueMessageID.substring(0, 2) + ":"
                + sequenceNumber + ":"
                + firstWord + lastWord;

        return combinedHash.toUpperCase();
    }

    /**
     * Rubric Method: String: SentMessage()
     */
    public String SentMessage(int choice) {
        if (choice == 1) {
            sentMessagesList.add(this);
            return "Message successfully sent.";
        } else if (choice == 2) {
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            storeMessage();
            return "Message successfully stored.";
        }
        return "Invalid selection.";
    }

    /**
     * Rubric Method: String: printMessages()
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
     */
    public int returnTotalMessagess() {
        return sentMessagesList.size();
    }

    /**
     * Rubric Method: storeMessage()
     * Fulfills JSON storage requirement with student attribution and zero external dependencies.
     */
    public void storeMessage() {
        String jsonBlock = "{\n" +
                "  \"uniqueMessageID\": \"" + this.uniqueMessageID + "\",\n" +
                "  \"sequenceNumber\": " + this.sequenceNumber + ",\n" +
                "  \"recipientPhone\": \"" + this.recipientPhone + "\",\n" +
                "  \"messageText\": \"" + this.messageText.replace("\"", "\\\"") + "\",\n" +
                "  \"messageHash\": \"" + this.createMessageHash() + "\",\n" +
                "  \"attributedDeveloper\": \"[Insert Your Name and Student Number Here]\"\n" +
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