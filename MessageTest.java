package com.example.quickchat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class MessageTest {

   
    private Message message;

    
    @BeforeEach
    void setUp() {
        
        Message.resetAll();

  
        message = new Message();
    }

   
    @Test
    void testMessageLength_withinLimit_returnsSuccess() {
        String result = message.checkMessageLength(
                "Hi Mike, can you join us for dinner tonight?");

        assertEquals(
            "Message ready to send.",
            result,
            "Short message should return 'Message ready to send.'"
        );
    }

   
    @Test
    void testMessageLength_overLimit_returnsFailureWithCount() {
        
        String longMessage = "A".repeat(260);

        String result = message.checkMessageLength(longMessage);

        assertEquals(
            "Message exceeds 250 characters by 10; please reduce the size.",
            result,
            "260-char message should report it exceeds by 10"
        );
    }

    
    @Test
    void testMessageLength_exactly250Chars_returnsSuccess() {
        String exactMessage = "A".repeat(250);

        String result = message.checkMessageLength(exactMessage);

        assertEquals(
            "Message ready to send.",
            result,
            "Exactly 250 characters should be valid"
        );
    }

   
    @Test
    void testRecipientCell_valid_returnsSuccess() {
        String result = message.checkRecipientCell("+27718693002");

        assertEquals(
            "Cell phone number successfully captured.",
            result,
            "+27718693002 should be a valid recipient number"
        );
    }

    
    @Test
    void testRecipientCell_invalid_returnsFailure() {
        String result = message.checkRecipientCell("08575975889");

        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. " +
            "Please correct the number and try again.",
            result,
            "08575975889 should be invalid - no + international code"
        );
    }

    
    @Test
    void testRecipientCell_valid_returnsTrue() {
        assertTrue(
            message.checkRecipientCell("+27718693002").contains("successfully"),
            "Valid number response should contain 'successfully'"
        );
    }

    
    @Test
    void testRecipientCell_invalid_returnsFalse() {
        assertFalse(
            message.checkRecipientCell("08575975889").contains("successfully"),
            "Invalid number response should NOT contain 'successfully'"
        );
    }

    
    @Test
    void testCreateMessageHash_correctFormat() {
        Message msg = new Message(1, "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");

        String hash = msg.getMessageHash();

       
        assertEquals(hash.toUpperCase(), hash,
                "Hash should be all uppercase");

       
        assertTrue(hash.contains(":1:"),
                "Hash should contain ':1:' for message number 1");

       
        assertTrue(hash.endsWith("HITONIGHT?"),
                "Hash should end with HITONIGHT? (first + last word in caps)");
    }

    
    @Test
    void testCreateMessageHash_message2_correctFormat() {
        Message msg = new Message(2, "+27838968976",
                "Hi Keegan, did you receive the payment?");

        String hash = msg.getMessageHash();

        assertTrue(hash.contains(":2:"),
                "Hash should contain ':2:' for message number 2");
        assertTrue(hash.endsWith("HIPAYMENT?"),
                "Hash should end with HIPAYMENT?");
    }

    
    @Test
    void testCreateMessageHash_multipleMessagesInLoop() {
        // Test data: message text → expected hash ending
        String[] messages = {
            "Hi Mike, can you join us for dinner tonight?",
            "Hi Keegan, did you receive the payment?"
        };
        String[] expectedEndings = {
            "HITONIGHT?",
            "HIPAYMENT?"
        };

       
        for (int i = 0; i < messages.length; i++) {
            Message msg = new Message(i + 1, "+27718693002", messages[i]);
            String hash = msg.getMessageHash();

            assertTrue(
                hash.endsWith(expectedEndings[i]),
                "Message " + (i + 1) + " hash should end with: " + expectedEndings[i]
                + " but was: " + hash
            );
        }
    }

    
    @Test
    void testMessageID_isGenerated_andCorrectLength() {
        Message msg = new Message(1, "+27718693002", "Test message");

        String id = msg.getMessageID();

       
        assertNotNull(id, "Message ID should not be null");

        
        assertEquals(10, id.length(),
                "Message ID should be exactly 10 characters long. Generated: " + id);

        
        System.out.println("Message ID generated: " + id);
    }

    
    @Test
    void testCheckMessageID_validID_returnsTrue() {
        assertTrue(
            message.checkMessageID("7345678901"),
            "10-character ID should be valid"
        );
    }

   
    @Test
    void testCheckMessageID_tooLong_returnsFalse() {
        assertFalse(
            message.checkMessageID("73456789012"),
            "11-character ID should be invalid"
        );
    }


    @Test
    void testSentMessage_sendChoice_returnsSuccessSent() {
        Message msg = new Message(1, "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");

        String result = msg.sentMessage(1); 

        assertEquals(
            "Message successfully sent.",
            result,
            "Choosing option 1 should send the message"
        );
    }

   
    @Test
    void testSentMessage_disregardChoice_returnsDeletePrompt() {
        Message msg = new Message(2, "+27838968976",
                "Hi Keegan, did you receive the payment?");

        String result = msg.sentMessage(2); 

        assertEquals(
            "Press 0 to delete the message.",
            result,
            "Choosing option 2 should disregard the message"
        );
    }

   
    @Test
    void testSentMessage_storeChoice_returnsSuccessStored() {
        Message msg = new Message(1, "+27718693002", "Test message");

        String result = msg.sentMessage(3); 
        assertEquals(
            "Message successfully stored.",
            result,
            "Choosing option 3 should store the message"
        );
    }

    @Test
    void testReturnTotalMessages_afterSending_returnsCorrectCount() {
        
        Message msg1 = new Message(1, "+27718693002", "Hello!");
        msg1.sentMessage(1);
        Message msg2 = new Message(2, "+27718693002", "How are you?");
        msg2.sentMessage(1);

        
        Message msg3 = new Message(3, "+27718693002", "This gets discarded");
        msg3.sentMessage(2); 
        
        assertEquals(
            2,
            msg1.returnTotalMessages(),
            "Total sent should be 2 (discarded message does not count)"
        );
    }

    
    @Test
    void testPrintMessages_afterOneSent_containsMessageDetails() {
        Message msg = new Message(1, "+27718693002",
                "Hi Mike, can you join us for dinner tonight?");
        msg.sentMessage(1); 

        String output = msg.printMessages();

      
        assertTrue(output.contains(msg.getMessageID()),
                "printMessages should contain the message ID");
        assertTrue(output.contains(msg.getMessageHash()),
                "printMessages should contain the message hash");
        assertTrue(output.contains("+27718693002"),
                "printMessages should contain the recipient");
        assertTrue(output.contains("Hi Mike, can you join us for dinner tonight?"),
                "printMessages should contain the message text");
    }

    
    @Test
    void testPrintMessages_noMessagesSent_returnsNoMessagesText() {
        String result = message.printMessages();

        assertEquals(
            "No messages sent yet.",
            result,
            "Should say no messages when nothing has been sent"
        );
    }
}
