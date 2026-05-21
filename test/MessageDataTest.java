package test;

import org.junit.Test;
import static org.junit.Assert.*;
import registration.MessageData;

public class MessageDataTest {

    @Test
    public void testCheckMessageLengthSuccess() {
        // A valid short message
        String validMsg = "Hi Mike, can you join us for dinner tonight?";
        String expected = "Message ready to send.";
        String actual = MessageData.checkMessageLengthResult(validMsg);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckMessageLengthFailure() {
        // Create an intentionally long string (255 characters)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 255; i++) {
            sb.append("A");
        }
        String invalidMsg = sb.toString();
        String expected = "Message exceeds 250 characters by 5, please reduce size.";
        String actual = MessageData.checkMessageLengthResult(invalidMsg);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientFormatSuccess() {
        // Valid international format (12 characters, starts with +)
        String validRecipient = "+27718693002";
        String expected = "Cell phone number successfully captured.";
        String actual = MessageData.checkRecipientFormatResult(validRecipient);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientFormatFailure() {
        // Invalid format (Starts with local code instead of international prefix)
        String invalidRecipient = "08575975889";
        String expected = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        String actual = MessageData.checkRecipientFormatResult(invalidRecipient);
        assertEquals(expected, actual);
    }
}