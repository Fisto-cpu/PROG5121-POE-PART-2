package chatapplication;

import java.util.Scanner;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Message> sentMessages = new ArrayList<>();
    private static List<Message> storedMessages = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();
        
        // Part 1: Registration and Login (existing functionality)
        System.out.println("=== Registration ===");
        
        // Get user details
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter cell phone number (e.g., +27831234567): ");
        String cellPhoneNumber = scanner.nextLine();
        
        // Attempt registration
        String registrationResult = loginSystem.registerUser(firstName, lastName, username, password, cellPhoneNumber);
        System.out.println("\n" + registrationResult);
        
        // If registration successful, proceed to login
        if (loginSystem.isRegistered()) {
            System.out.println("\n=== Login ===");
            System.out.print("Enter username: ");
            String loginUsername = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String loginPassword = scanner.nextLine();
            
            String loginResult = loginSystem.returnLoginStatus(loginUsername, loginPassword);
            System.out.println("\n" + loginResult);
            
            // Part 2: ONLY if login successful, start messaging system
            if (loginSystem.loginUser(loginUsername, loginPassword)) {
                startMessagingSystem(scanner, loginSystem);
            }
        }
        
        scanner.close();
    }

    private static void startMessagingSystem(Scanner scanner, Login loginSystem) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("Welcome to QuickChat, " + loginSystem.getFirstName() + "!");
        System.out.println("=".repeat(40));
        
        // Get number of messages
        int numMessages = getNumberOfMessages(scanner);
        
        // Main messaging loop
        runMessagingMenu(scanner, numMessages);
    }

    private static int getNumberOfMessages(Scanner scanner) {
        int numMessages = 0;
        boolean validInput = false;
        
        while (!validInput) {
            System.out.print("\nHow many messages do you wish to enter? ");
            try {
                numMessages = Integer.parseInt(scanner.nextLine());
                if (numMessages > 0) {
                    validInput = true;
                    System.out.println("You can send up to " + numMessages + " messages.");
                } else {
                    System.out.println("Please enter a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        return numMessages;
    }

    private static void runMessagingMenu(Scanner scanner, int numMessages) {
        boolean running = true;
        int messagesProcessed = 0;
        
        while (running && messagesProcessed < numMessages) {
            displayMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    if (messagesProcessed < numMessages) {
                        sendMessage(scanner);
                        messagesProcessed++;
                        System.out.println("\nMessages remaining: " + (numMessages - messagesProcessed));
                    } else {
                        System.out.println("You have reached your message limit of " + numMessages + " messages.");
                    }
                    break;
                    
                case "2":
                    showRecentMessages();
                    break;
                    
                case "3":
                    running = false;
                    displaySessionSummary();
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
        
        // If loop ends because message limit reached
        if (messagesProcessed >= numMessages) {
            displaySessionSummary();
            System.out.println("You've reached your message limit. Session ending.");
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== QuickChat Menu ===");
        System.out.println("1) Send Message");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.print("Choose an option (1-3): ");
    }

    private static void showRecentMessages() {
        System.out.println("\n=== Recently Sent Messages ===");
        if (sentMessages.isEmpty()) {
            System.out.println("No messages sent yet.");
        } else {
            for (int i = 0; i < sentMessages.size(); i++) {
                System.out.println("\nMessage " + (i + 1) + ":");
                System.out.println(sentMessages.get(i).printMessages());
            }
        }
        
        // Show JSON stored messages
        System.out.println("\n=== Messages Stored in JSON ===");
        String jsonMessages = Message.readStoredMessagesFromJSON();
        System.out.println(jsonMessages);
    }

    private static void sendMessage(Scanner scanner) {
        System.out.println("\n--- Create New Message ---");
        
        // Get and validate recipient
        String recipient = getValidRecipient(scanner);
        if (recipient == null) return; // User cancelled
        
        // Get and validate message content
        String messageContent = getValidMessageContent(scanner);
        if (messageContent == null) return; // User cancelled
        
        // Create message and handle sending options
        handleMessageOptions(scanner, recipient, messageContent);
    }

    private static String getValidRecipient(Scanner scanner) {
        while (true) {
            System.out.print("Enter recipient's cell number (e.g., +27831234567): ");
            String recipient = scanner.nextLine();
            
            // Validate using existing Login functionality
            Login tempCheck = new Login();
            tempCheck.setCellPhoneNumber(recipient);
            
            if (tempCheck.checkCellPhoneNumber()) {
                System.out.println("✓ Cell phone number successfully captured.");
                return recipient;
            } else {
                System.out.println("✗ Cell phone number is incorrectly formatted.");
                System.out.print("Try again? (y/n): ");
                String tryAgain = scanner.nextLine();
                if (!tryAgain.equalsIgnoreCase("y")) {
                    return null;
                }
            }
        }
    }

    private static String getValidMessageContent(Scanner scanner) {
        while (true) {
            System.out.print("Enter your message (max 250 characters): ");
            String messageContent = scanner.nextLine();
            
            if (messageContent.length() <= 250) {
                System.out.println("✓ Message ready to send.");
                return messageContent;
            } else {
                int excessChars = messageContent.length() - 250;
                System.out.println("✗ Message exceeds 250 characters by " + excessChars + ", please reduce size.");
                System.out.print("Try again? (y/n): ");
                String tryAgain = scanner.nextLine();
                if (!tryAgain.equalsIgnoreCase("y")) {
                    return null;
                }
            }
        }
    }

    private static void handleMessageOptions(Scanner scanner, String recipient, String messageContent) {
        Message message = new Message(recipient, messageContent);
        
        System.out.println("\n--- Message Preview ---");
        System.out.println(message.printMessages());
        
        System.out.println("\nChoose action:");
        System.out.println("1) Send Message Now");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message for Later (JSON)");
        System.out.print("Select option (1-3): ");
        
        String optionStr = scanner.nextLine();
        try {
            int option = Integer.parseInt(optionStr);
            String result = message.sentMessage(option);
            System.out.println("\n" + result);
            
            if (option == 1) {
                sentMessages.add(message);
                showMessageConfirmation(message);
            } else if (option == 3) {
                storedMessages.add(message);
                System.out.println("Message has been saved to messages.json file.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid option. Message discarded.");
        }
    }

    private static void showMessageConfirmation(Message message) {
        JOptionPane.showMessageDialog(null, 
            "✅ Message Sent Successfully!\n\n" + 
            message.printMessages(),
            "QuickChat - Message Sent",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private static void displaySessionSummary() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("SESSION SUMMARY");
        System.out.println("=".repeat(40));
        System.out.println("Total messages sent: " + Message.returnTotalMessages());
        System.out.println("Messages stored for later: " + storedMessages.size());
        
        // Show JSON storage info
        String jsonContent = Message.readStoredMessagesFromJSON();
        if (!jsonContent.equals("No messages stored in JSON file yet.")) {
            System.out.println("Messages saved to JSON file: Yes");
        }
        
        System.out.println("Thank you for using QuickChat!");
    }
}