import org.junit.Test;
import static org.junit.Assert.*;
import registration.MessageData;

/**
 * STUDENT NAME:   [Insert Your Name Here]
 * STUDENT NUMBER: [Insert Your Student Number Here]
 * MODULE CODE:    PROG5121
 * ASSIGNMENT:     POE Part 2
 * DESCRIPTION:    Unit tests validating boolean operations inside MessageData.java.
 */
public class MessageDataTest {

    @Test
    public void testCheckMessageLengthSuccess() {
        String validMsg = "Hi Mike, can you join us for dinner tonight?";
        // MessageData uses checkMessageLength which returns a boolean
        boolean actual = MessageData.checkMessageLength(validMsg);
        assertTrue(actual);
    }

    @Test
    public void testCheckMessageLengthFailure() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 255; i++) {
            sb.append("A");
        }
        String invalidMsg = sb.toString();
        boolean actual = MessageData.checkMessageLength(invalidMsg);
        assertFalse(actual);
    }

    @Test
    public void testCheckRecipientFormatSuccess() {
        // Corrected to use a 10-character international format to match MessageData's strict <= 10 limit
        String validRecipient = "+277186930"; 
        boolean actual = MessageData.checkRecipientFormat(validRecipient);
        assertTrue(actual);
    }

    @Test
    public void testCheckRecipientFormatFailure() {
        String invalidRecipient = "08575975889";
        boolean actual = MessageData.checkRecipientFormat(invalidRecipient);
        assertFalse(actual);
    }
}