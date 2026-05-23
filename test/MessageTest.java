/**
 * STUDENT NAME:   [Insert Your Name Here]
 * STUDENT NUMBER: [Insert Your Student Number Here]
 * MODULE CODE:    PROG5121
 * ASSIGNMENT:     POE Part 2
 * DESCRIPTION:    Automated JUnit unit tests asserting character length boundaries,
 *                 recipient regex codes, and exact structural hashing evaluations.
 */

package test;

import org.junit.Test;
import static org.junit.Assert.*;
import registration.Message;

public class MessageTest {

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
        // Verification of Test Case 1 Hash
        Message message = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        
        // Inject prefix "00" manually to verify hash evaluation output deterministically
        message.setUniqueMessageID("0012345678");
        
        String expectedHash = "00:0:HITONIGHT";
        String actualHash = message.createMessageHash();
        assertEquals(expectedHash, actualHash);
    }
}