/**
 * STUDENT NAME:   [Shannon September]
 * STUDENT NUMBER: [ST10485361]
 * MODULE CODE:    PROG5121
 * ASSIGNMENT:     POE Part 3
 * DESCRIPTION:    Attributed Message entity object containing message parsing,
 *                 validation, hashing, parallel list operations, and JSON retrieval.
 */

package registration;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

public class Message {

    private String uniqueMessageID;
    private int sequenceNumber; // 0-based sequence counter for exact hashing matching
    private String recipientPhone;
    private String messageText;

    // SECTION 1: Standard Static Array Declarations (Fulfills Step 1.1 Requirements)
    private static final List<String> sentMessages = new ArrayList<>();
    private static final List<String> disregardedMessages = new ArrayList<>();
    private static final List<String> storedMessages = new ArrayList<>();
    private static final List<String> messageHashes = new ArrayList<>();
    private static final List<String> messageIDs = new ArrayList<>();
    
    // Additional parallel list recommended in Step 4.2 to track recipients in parallel
    private static final List<String> recipientList = new ArrayList<>();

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
     */
    private String generateRandomID() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    /**
     * Package-private setter to allow injecting deterministic Message IDs 
     * during automated JUnit verification.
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
     */
    public String createMessageHash() {
        if (messageText == null || messageText.trim().isEmpty()) {
            return (uniqueMessageID.substring(0, 2) + ":" + sequenceNumber + ":EMPTY").toUpperCase();
        }

        String cleanedText = messageText.trim();
        String[] words = cleanedText.split("\\s+");

        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");

        String combinedHash = uniqueMessageID.substring(0, 2) + ":"
                + sequenceNumber + ":"
                + firstWord + lastWord;

        return combinedHash.toUpperCase();
    }

    /**
     * Rubric Method: String: SentMessage()
     * Updates and populates parallel arrays dynamically based on user choices.
     */
    public String SentMessage(int choice) {
        if (choice == 1) {
            // Option 1: Send Message
            sentMessages.add(this.messageText);
            storedMessages.add(""); // Placeholder in storedMessages to keep indexes perfectly parallel
            messageIDs.add(this.uniqueMessageID);
            messageHashes.add(this.createMessageHash());
            recipientList.add(this.recipientPhone);
            return "Message successfully sent.";
        } else if (choice == 2) {
            // Option 2: Disregard Message
            disregardedMessages.add(this.messageText);
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            // Option 3: Store Message
            storeMessage();
            
            // Populating storedMessages directly for the current runtime session
            storedMessages.add(this.messageText);
            sentMessages.add(""); // Placeholder in sentMessages to keep indexes perfectly parallel
            messageIDs.add(this.uniqueMessageID);
            messageHashes.add(this.createMessageHash());
            recipientList.add(this.recipientPhone);
            return "Message successfully stored.";
        }
        return "Invalid selection.";
    }

    /**
     * Rubric Method: String: printMessages()
     * Generates a beautifully formatted report of all SENT messages using the parallel lists.
     */
    public static String printMessages() {
        StringBuilder report = new StringBuilder();
        report.append("=== Message Report ===\n");
        boolean hasSent = false;
        
        // Loop through parallel structures and only output entries flagged as "Sent" (non-empty in sentMessages)
        for (int i = 0; i < sentMessages.size(); i++) {
            String msg = sentMessages.get(i);
            if (msg != null && !msg.isEmpty()) {
                hasSent = true;
                report.append("Message Hash: ").append(messageHashes.get(i)).append("\n")
                      .append("Recipient: ").append(recipientList.get(i)).append("\n")
                      .append("Message: ").append(msg).append("\n")
                      .append("-----------------------------\n");
            }
        }
        
        if (!hasSent) {
            return "No messages sent yet during this session.";
        }
        return report.toString();
    }

    /**
     * Rubric Method: Int: returnTotalMessagess()
     * Returns total messages successfully sent.
     */
    public int returnTotalMessagess() {
        int count = 0;
        for (String msg : sentMessages) {
            if (msg != null && !msg.isEmpty()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Rubric Method: storeMessage()
     * Fulfills JSON storage requirement with student attribution.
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

    // =========================================================================
    // SECTION 5: Reading the JSON File (Fulfills Section 5 Requirements)
    // =========================================================================
    
    /**
     * Method loadStoredMessages
     * Reads "messages.json" sequentially, parsing line-by-line using buffered reading.
     * 
     * ATTRIBUTION LICENSE & SOURCE URL:
     * This JSON reading and stream-parsing structure is adapted from recommendations
     * available on the official Maven org.json repository and standard Java I/O practices.
     * Library Source: https://mvnrepository.com/artifact/org.json/json
     */
    public static void loadStoredMessages() {
        File file = new File("messages.json");
        if (!file.exists()) {
            return; // Exit gracefully if the JSON file is not yet created
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            StringBuilder currentJsonBlock = new StringBuilder();
            
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                
                currentJsonBlock.append(line).append("\n");
                
                // End of an individual JSON Object
                if (trimmed.endsWith("}")) {
                    try {
                        JSONObject json = new JSONObject(currentJsonBlock.toString());
                        String id = json.optString("uniqueMessageID", "");
                        String recipient = json.optString("recipientPhone", "");
                        String text = json.optString("messageText", "");
                        String hash = json.optString("messageHash", "");
                        
                        // Prevent loading duplicate messages into active arrays
                        if (!messageIDs.contains(id)) {
                            storedMessages.add(text);
                            sentMessages.add(""); // Parallel alignment placeholder
                            messageIDs.add(id);
                            messageHashes.add(hash);
                            recipientList.add(recipient);
                        }
                        
                        currentJsonBlock.setLength(0); // Clear buffer for next JSON block
                    } catch (Exception e) {
                        // Handle malformed block gracefully and continue
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading stored messages: " + e.getMessage());
        }
    }

    // =========================================================================
    // SECTION 2, 3, 4: Search, Delete and Report Helpers
    // =========================================================================

    /**
     * Displays all stored messages indicating the sender and recipient.
     */
    public static String displayAllStoredMessages() {
        StringBuilder sb = new StringBuilder();
        boolean hasStored = false;
        
        for (int i = 0; i < storedMessages.size(); i++) {
            String msg = storedMessages.get(i);
            if (msg != null && !msg.isEmpty()) {
                hasStored = true;
                sb.append("Sender: QuickChat User\n")
                  .append("Recipient: ").append(recipientList.get(i)).append("\n")
                  .append("Message: ").append(msg).append("\n")
                  .append("-----------------------------\n");
            }
        }
        
        if (!hasStored) {
            return "No stored messages found.";
        }
        return sb.toString();
    }

    /**
     * Searches storedMessages array and returns the message with the most characters.
     */
    public static String displayLongestMessage() {
        String longest = "";
        for (String msg : storedMessages) {
            if (msg != null && msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest;
    }

    /**
     * Searches the parallel messageIDs array and retrieves the matching message text.
     */
    public static String searchByMessageID(String id) {
        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(id)) {
                // Return either the sent or stored message associated with this ID
                if (sentMessages.get(i) != null && !sentMessages.get(i).isEmpty()) {
                    return sentMessages.get(i);
                } else if (storedMessages.get(i) != null && !storedMessages.get(i).isEmpty()) {
                    return storedMessages.get(i);
                }
            }
        }
        return "Message not found.";
    }

    /**
     * Searches the parallel recipient list and returns all matched messages.
     */
    public static String searchByRecipient(String recipient) {
        StringBuilder results = new StringBuilder();
        for (int i = 0; i < recipientList.size(); i++) {
            if (recipientList.get(i).equals(recipient)) {
                String messageToAppend = "";
                if (sentMessages.get(i) != null && !sentMessages.get(i).isEmpty()) {
                    messageToAppend = sentMessages.get(i);
                } else if (storedMessages.get(i) != null && !storedMessages.get(i).isEmpty()) {
                    messageToAppend = storedMessages.get(i);
                }
                
                if (!messageToAppend.isEmpty()) {
                    if (results.length() > 0) {
                        results.append(" AND "); // Formats to matching test: "Msg1 AND Msg2"
                    }
                    results.append(messageToAppend);
                }
            }
        }
        return results.toString();
    }

    /**
     * Deletes entries across all parallel structures synchronously at matching hash index.
     */
    public static String deleteByHash(String hash) {
        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash)) {
                String deletedText = "";
                if (sentMessages.get(i) != null && !sentMessages.get(i).isEmpty()) {
                    deletedText = sentMessages.get(i);
                } else if (storedMessages.get(i) != null && !storedMessages.get(i).isEmpty()) {
                    deletedText = storedMessages.get(i);
                }
                
                // Synchronous deletion to maintain perfect parallel index mapping
                sentMessages.remove(i);
                storedMessages.remove(i);
                messageIDs.remove(i);
                messageHashes.remove(i);
                recipientList.remove(i);
                
                return "Message: " + deletedText + " successfully deleted.";
            }
        }
        return "Hash not found.";
    }

    /**
     * Reset/Clear utility specifically used by JUnit tests to avoid cross-contamination.
     */
    public static void clearAllMessages() {
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        messageIDs.clear();
        recipientList.clear();
    }

    // Package-private Getters allowing JUnit Verification
    public static List<String> getSentMessages() { return sentMessages; }
    public static List<String> getStoredMessages() { return storedMessages; }
    public static List<String> getDisregardedMessages() { return disregardedMessages; }
    public static List<String> getMessageHashes() { return messageHashes; }
    public static List<String> getMessageIDs() { return messageIDs; }
    public static List<String> getRecipientList() { return recipientList; }

    public String getUniqueMessageID() { return uniqueMessageID; }
    public int getSequenceNumber() { return sequenceNumber; }
    public String getRecipientPhone() { return recipientPhone; }
    public String getMessageText() { return messageText; }
}