package test;

import org.junit.Test;
import static org.junit.Assert.*;
import registration.Message;

public class MessageTest {

    @Test
    public void testCheckMessageLengthSuccess() {
        String validMsg = "Hi Mike, can you join us for dinner tonight?";
        String expected = "Message sent";
        String actual = Message.checkMessageLengthResult(validMsg);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckMessageLengthFailure() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            sb.append("X");
        }
        String invalidMsg = sb.toString();
        String expected = "please enter a message of less than 250 characters.";
        String actual = Message.checkMessageLengthResult(invalidMsg);
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientCellSuccess() {
        Message message = new Message(1, "+27718693002", "Hello World");
        String expected = "Cell phone number successfully captured.";
        String actual = message.checkRecipientCell();
        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientCellFailure() {
        Message message = new Message(2, "08575975889", "Hello World");
        String expected = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        String actual = message.checkRecipientCell();
        assertEquals(expected, actual);
    }
}