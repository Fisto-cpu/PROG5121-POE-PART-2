package chatapplication;

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {
    
    @Test
    public void testMessageLengthSuccess() {
        Message message = new Message("+27831234567", "Short message");
        boolean isValid = message.getMessage().length() <= 250;
        assertTrue("Message should be valid when under 250 chars", isValid);
    }
    
    @Test
    public void testMessageLengthFailure() {
        String longMessage = "This is a very long message that exceeds the 250 character limit. "
                + "This is a very long message that exceeds the 250 character limit. "
                + "This is a very long message that exceeds the 250 character limit. "
                + "This is a very long message that exceeds the 250 character limit.";
        Message message = new Message("+27831234567", longMessage);
        boolean isValid = message.getMessage().length() <= 250;
        assertFalse("Message should be invalid when over 250 chars", isValid);
    }
    
    @Test
    public void testRecipientNumberCorrect() {
        Message message = new Message("+27831234567", "Test message");
        int result = message.checkRecipientCell();
        assertEquals("Valid SA number should return 1", 1, result);
    }
    
    @Test
    public void testRecipientNumberIncorrect() {
        Message message = new Message("08966553", "Test message");
        int result = message.checkRecipientCell();
        assertEquals("Invalid number should return 0", 0, result);
    }
    
    @Test
    public void testMessageHashFormat() {
        Message message = new Message("+27831234567", "Hi Mike can you join us for dinner tonight");
        String hash = message.createMessageHash();
        // Should be in format: XX:X:WORDWORD
        assertTrue("Hash should match format", hash.matches("^\\d{2}:\\d+:[A-Z]+[A-Z]+$"));
    }
    
    @Test
    public void testMessageIDCreated() {
        Message message = new Message("+27831234567", "Test message");
        assertTrue("Message ID should be valid", message.checkMessageID());
        assertTrue("Message ID should be 10 chars or less", message.getMessageID().length() <= 10);
    }
    
    @Test
    public void testMessageSentOption1() {
        Message message = new Message("+27831234567", "Test message");
        String result = message.sentMessage(1);
        assertEquals("Option 1 should send message", "Message successfully sent.", result);
    }
    
    @Test
    public void testMessageSentOption2() {
        Message message = new Message("+27831234567", "Test message");
        String result = message.sentMessage(2);
        assertEquals("Option 2 should disregard message", "Press 0 to delete message.", result);
    }
    
    @Test
    public void testMessageSentOption3() {
        Message message = new Message("+27831234567", "Test message");
        String result = message.sentMessage(3);
        assertEquals("Option 3 should store message", "Message successfully stored.", result);
    }
    
    @Test
    public void testTotalMessagesCounter() {
        int initialCount = Message.returnTotalMessages();
        Message message1 = new Message("+27831234567", "Test message 1");
        message1.sentMessage(1); // Send first message
        
        Message message2 = new Message("+27831234567", "Test message 2"); 
        message2.sentMessage(1); // Send second message
        
        int finalCount = Message.returnTotalMessages();
        assertEquals("Total messages should increase by 2", initialCount + 2, finalCount);
    }
}