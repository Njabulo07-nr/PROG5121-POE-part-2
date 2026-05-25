package com.example.quickchat;

import java.util.Random;
import java.util.ArrayList;


public class Message {



    private String  messageID;      
    private int     messageNumber;  
    private String  recipient;      
    private String  messagePayload; 
    private String  messageHash;    
    private String  status;         

    
    private static int totalMessagesSent = 0;

    
    private static ArrayList<Message> sentMessages       = new ArrayList<>();
    private static ArrayList<Message> storedMessages     = new ArrayList<>();
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();

    
    public static final String STATUS_SENT        = "Sent";
    public static final String STATUS_STORED      = "Stored";
    public static final String STATUS_DISREGARDED = "Disregarded";

    
    public Message(int messageNumber, String recipient, String messagePayload) {
        this.messageNumber  = messageNumber;
        this.recipient      = recipient;
        this.messagePayload = messagePayload;
        this.messageID      = generateMessageID();   
        this.messageHash    = createMessageHash();  
    }

    
    public Message() {}

   
    public boolean checkMessageID(String id) {
        
        return id != null && id.length() <= 10;
    }

    
    public String checkRecipientCell(String cellNumber) {
       
        String regex = "\\+[0-9]{10,11}";

        if (cellNumber != null && cellNumber.matches(regex)) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. " +
               "Please correct the number and try again.";
    }

    
        Random random = new Random();
        // This always gives us exactly a 10-digit number
        long id = Math.abs(random.nextLong() % 9000000000L) + 1000000000L;
        return String.valueOf(id);
    }

    
    public String createMessageHash() {
        String idPrefix = (messageID != null && messageID.length() >= 2)
                          ? messageID.substring(0, 2) 
                          : "00";

        String[] words;
        if (messagePayload != null && !messagePayload.trim().isEmpty()) {
            words = messagePayload.trim().split("\\s+");
        } else {
            words = new String[]{"", ""};  


        String firstWord = words[0];
        String lastWord  = words[words.length - 1]; 

       
        String hash = idPrefix + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    
    public String checkMessageLength(String payload) {
        if (payload == null) {
            return "Message ready to send.";
        }

        int length = payload.length();

        if (length <= 250) {
            return "Message ready to send.";
        } else {
            
            int excess = length - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

   
    public String sentMessage(int choice) {
       
        switch (choice) {
            case 1:
              
                this.status = STATUS_SENT;
                sentMessages.add(this);   
                totalMessagesSent++;      
                return "Message successfully sent.";

            case 2:
               
                this.status = STATUS_DISREGARDED;
                disregardedMessages.add(this);
                return "Press 0 to delete the message.";

            case 3:
                
                this.status = STATUS_STORED;
                storedMessages.add(this);
                return "Message successfully stored.";

            default:
                return "Invalid option. Please choose 1, 2, or 3.";
        }
    }

   
    public String printMessages() {
       
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n========== SENT MESSAGES ==========\n");

        for (Message m : sentMessages) {
            sb.append("Message ID   : ").append(m.getMessageID()).append("\n");
            sb.append("Message Hash : ").append(m.getMessageHash()).append("\n");
            sb.append("Recipient    : ").append(m.getRecipient()).append("\n");
            sb.append("Message      : ").append(m.getMessagePayload()).append("\n");
            sb.append("------------------------------------\n");
        }

        return sb.toString();
    }

    
    public int returnTotalMessages() {
        return totalMessagesSent;
    }

    
    public static void resetAll() {
        totalMessagesSent = 0;
        sentMessages.clear();
        storedMessages.clear();
        disregardedMessages.clear();
    }

   
    public String getMessageID()      { return messageID; }
    public int    getMessageNumber()  { return messageNumber; }
    public String getRecipient()      { return recipient; }
    public String getMessagePayload() { return messagePayload; }
    public String getMessageHash()    { return messageHash; }
    public String getStatus()         { return status; }

   
    public static ArrayList<Message> getSentMessages()         { return sentMessages; }
    public static ArrayList<Message> getStoredMessages()       { return storedMessages; }
    public static ArrayList<Message> getDisregardedMessages()  { return disregardedMessages; }
}
