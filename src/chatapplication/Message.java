package chatapplication;

import java.util.Random;
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Message {
    private String messageID;
    private int numSentMessages;
    private String recipient;
    private String message;
    private String messageHash;
    private static int totalMessagesSent = 0;
    private static int messageCounter = 0;

    // Constructor
    public Message(String recipient, String message) {
        this.messageID = generateMessageID();
        this.numSentMessages = ++messageCounter;
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }

    // Getters and setters
    public String getMessageID() { return messageID; }
    public void setMessageID(String messageID) { this.messageID = messageID; }

    public int getNumSentMessages() { return numSentMessages; }
    public void setNumSentMessages(int numSentMessages) { this.numSentMessages = numSentMessages; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getMessageHash() { return messageHash; }
    public void setMessageHash(String messageHash) { this.messageHash = messageHash; }

    public static int getTotalMessagesSent() { return totalMessagesSent; }

    // Check if message ID is valid (not more than 10 characters)
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    // Check recipient cell number format
    public int checkRecipientCell() {
        if (recipient == null) {
            return -1; // Invalid
        }
        
        // Use Login class validation directly
        Login tempLogin = new Login();
        tempLogin.setCellPhoneNumber(recipient);
        
        if (tempLogin.checkCellPhoneNumber()) {
            return 1; // Valid
        } else {
            return 0; // Invalid format
        }
    }

    // Create message hash
    public String createMessageHash() {
        String firstTwoID = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        
        // Extract first and last words from message
        String[] words = message.split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        
        return (firstTwoID + ":" + numSentMessages + ":" + firstWord + lastWord).toUpperCase();
    }

    // Generate random 10-digit message ID
    private String generateMessageID() {
        Random rand = new Random();
        long id = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }

    // Send message with options
    public String sentMessage(int option) {
        switch (option) {
            case 1: // Send Message
                totalMessagesSent++;
                return "Message successfully sent.";
            case 2: // Disregard Message
                return "Press 0 to delete message.";
            case 3: // Store Message
                storeMessageToJSON();
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }

    // Print message details
    public String printMessages() {
        return String.format(
            "Message ID: %s\nMessage Hash: %s\nRecipient: %s\nMessage: %s",
            messageID, messageHash, recipient, message
        );
    }

    // Return total messages sent
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // JSON Storage Method - Manual JSON formatting (NO external library needed)
    public void storeMessageToJSON() {
        try {
            // Create JSON string manually
            String jsonEntry = String.format(
                "  {\n" +
                "    \"messageID\": \"%s\",\n" +
                "    \"numSentMessages\": %d,\n" +
                "    \"recipient\": \"%s\",\n" +
                "    \"message\": \"%s\",\n" +
                "    \"messageHash\": \"%s\"\n" +
                "  }",
                messageID, numSentMessages, recipient, 
                message.replace("\"", "\\\""), // Escape quotes in message
                messageHash
            );
            
            // Handle file creation and appending
            String filename = "messages.json";
            boolean fileExists = Files.exists(Paths.get(filename));
            
            if (!fileExists) {
                // Create new file with first entry
                try (FileWriter writer = new FileWriter(filename)) {
                    writer.write("[\n" + jsonEntry + "\n]");
                }
            } else {
                // Read existing content and append
                String existingContent = new String(Files.readAllBytes(Paths.get(filename)));
                existingContent = existingContent.trim();
                
                if (existingContent.endsWith("]")) {
                    // Remove closing bracket and add new entry
                    String newContent = existingContent.substring(0, existingContent.length() - 1) + 
                                      ",\n" + jsonEntry + "\n]";
                    try (FileWriter writer = new FileWriter(filename)) {
                        writer.write(newContent);
                    }
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error storing message to JSON: " + e.getMessage());
        }
    }

    // Read stored messages from JSON file
    public static String readStoredMessagesFromJSON() {
        try {
            String filename = "messages.json";
            if (Files.exists(Paths.get(filename))) {
                return new String(Files.readAllBytes(Paths.get(filename)));
            }
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + e.getMessage());
        }
        return "No messages stored in JSON file yet.";
    }
}