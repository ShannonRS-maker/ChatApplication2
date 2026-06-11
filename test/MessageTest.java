import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import registration.Message;

/**
 * STUDENT NAME:   [Insert Your Name Here]
 * STUDENT NUMBER: [Insert Your Student Number Here]
 * MODULE CODE:    PROG5121
 * ASSIGNMENT:     POE Part 3
 * DESCRIPTION:    Unit tests validating custom string-based responses and parallel arrays.
 */
public class MessageTest {

    @Before
    public void setUp() {
        // Clear global arrays before each test to guarantee isolated test execution
        Message.clearAllMessages();
        
        // Populate exactly matching Test Data Messages 1-5 from Step 7.1
        
        // Message 1 (Flag: Sent)
        Message m1 = new Message(0, "+27834557896", "Did you get the cake?");
        m1.setUniqueMessageID("1111111111");
        m1.SentMessage(1);
        
        // Message 2 (Flag: Stored)
        Message m2 = new Message(1, "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        m2.setUniqueMessageID("9876543210");
        m2.SentMessage(3);
        
        // Message 3 (Flag: Disregard)
        Message m3 = new Message(2, "+27834484567", "Yohoooo, I am at your gate.");
        m3.SentMessage(2);
        
        // Message 4 (Flag: Sent, Recipient/Developer: 0838884567)
        Message m4 = new Message(3, "0838884567", "It is dinner time !");
        m4.setUniqueMessageID("0838884567");
        m4.SentMessage(1);
        
        // Message 5 (Flag: Stored)
        Message m5 = new Message(4, "+27838884567", "Ok, I am leaving without you.");
        m5.setUniqueMessageID("5555555555");
        m5.SentMessage(3);
    }

    // =========================================================================
    // PART 2 PRE-EXISTING TESTS
    // =========================================================================

    @Test
    public void testCheckMessageLengthSuccess() {
        String validMsg = "Hi Mike, can you join us for dinner tonight?";
        String expected = "Message ready to send.";
        String actual = Message.checkMessageLengthResult(validMsg);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckMessageLengthFailure() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 255; i++) {
            sb.append("A");
        }
        String invalidMsg = sb.toString();
        
        String expected = "Message exceeds 250 characters by 5; please reduce the size.";
        String actual = Message.checkMessageLengthResult(invalidMsg);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientCellSuccess() {
        Message message = new Message(1, "+27718693002", "Hi Mike");
        String expected = "Cell phone number successfully captured.";
        String actual = message.checkRecipientCell();
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientCellFailure() {
        Message message = new Message(2, "08575975889", "Hi Keegan");
        String expected = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        String actual = message.checkRecipientCell();
        assertEquals(expected, actual);
    }

    @Test
    public void testCreateMessageHash() {
        Message message = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        message.setUniqueMessageID("0012345678");
        
        String expectedHash = "00:0:HITONIGHT";
        String actualHash = message.createMessageHash();
        assertEquals(expectedHash, actualHash);
    }

    // =========================================================================
    // PART 3 NEW REQUIRED TESTS
    // =========================================================================

    /**
     * Test 1: Sent Messages array correctly populated
     */
    @Test
    public void testSentMessagesArray_correctlyPopulated() {
        java.util.List<String> sMessages = Message.getSentMessages();
        
        boolean containsMsg1 = false;
        boolean containsMsg4 = false;
        
        for (String m : sMessages) {
            if (m.contains("Did you get the cake?")) {
                containsMsg1 = true;
            }
            if (m.contains("It is dinner time !")) {
                containsMsg4 = true;
            }
        }
        
        assertTrue(containsMsg1);
        assertTrue(containsMsg4);
    }

    /**
     * Test 2: Display the longest Message
     */
    @Test
    public void testDisplayLongestMessage_returnsCorrectMessage() {
        String expected = "Where are you? You are late! I have asked you to be on time.";
        String actual = Message.displayLongestMessage();
        assertEquals(expected, actual);
    }

    /**
     * Test 3: Search for messageID
     */
    @Test
    public void testSearchByMessageID_returnsCorrectMessage() {
        String expected = "It is dinner time !";
        String actual = Message.searchByMessageID("0838884567");
        assertEquals(expected, actual);
    }

    /**
     * Test 4: Search all the messages sent or stored regarding a particular recipient
     */
    @Test
    public void testSearchByRecipient_returnsAllMatchingMessages() {
        String results = Message.searchByRecipient("+27838884567");
        assertTrue(results.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(results.contains("Ok, I am leaving without you."));
    }

    /**
     * Test 5: Delete a message using a message hash
     */
    @Test
    public void testDeleteByHash_removesCorrectMessage() {
        // Message 2 details: ID "9876543210", sequence 1, text "Where are you? You are late! I have asked you to be on time."
        // Expected hash calculation: "98:1:WHERETIME"
        String testHash = "98:1:WHERETIME";
        
        String expectedOutput = "Message: Where are you? You are late! I have asked you to be on time. successfully deleted.";
        String actualOutput = Message.deleteByHash(testHash);
        
        assertEquals(expectedOutput, actualOutput);
        
        // Double-check alignment by verifying it has been removed from storedMessages
        assertFalse(Message.getStoredMessages().contains("Where are you? You are late! I have asked you to be on time."));
    }

    /**
     * Test 6: Display Report contains required elements
     */
    @Test
    public void testDisplayReport_containsRequiredFields() {
        String report = Message.printMessages();
        
        // Verify it contains details of Message 1 (hash, recipient, message)
        assertTrue(report.contains("+27834557896"));
        assertTrue(report.contains("Did you get the cake?"));
        
        // Verify it contains details of Message 4 (hash, recipient, message)
        assertTrue(report.contains("0838884567"));
        assertTrue(report.contains("It is dinner time !"));
    }
}