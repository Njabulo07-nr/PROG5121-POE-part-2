package com.example.quickchat;

import java.util.Scanner;

/
public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("----- WELCOME TO QUICKCHAT -----");
        System.out.println("================================");
        System.out.println("--------- Registration ---------");
        System.out.println("================================");

        Login app = new Login();

        System.out.print("Enter firstName: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter lastName: ");
        String lastName = scanner.nextLine();

        app = new Login("", "", "", firstName, lastName);

        String username;
        String password;
        String cellphone;

        while (true) {
            System.out.print("Enter Username: ");
            username = scanner.nextLine();
            if (app.checkusername(username)) {
                System.out.println("Username successfully captured.");
                break;
            } else {
                System.out.println("Username is not correctly formatted: please ensure that your " +
                        "username contains an underscore and is no more than five characters in length.");
            }
        }
 
        while (true) {
            System.out.print("Enter Password: ");
            password = scanner.nextLine();
            if (app.checkpassword(password)) {
                System.out.println("Password successfully captured.");
                break;
            } else {
                System.out.println("Password is not correctly formatted: please ensure that your " +
                        "password contains at least 8 characters, a capital letter, a number, and a special character.");
            }
        }

        while (true) {
            System.out.print("Enter Cellphone: ");
            cellphone = scanner.nextLine();
            if (app.checkCellPhone(cellphone)) {
                System.out.println("Cellphone successfully captured.");
                break;
            } else {
                System.out.println("Cellphone number is incorrectly formatted: please ensure that " +
                        "your cellphone number starts with a '+' followed by 10 or 11 digits.");
            }
        }

       
        app.setUsername(username);
        app.setPassword(password);
        app.setCellphone(cellphone);
        System.out.println("User registered successfully. You can now proceed to login.\n");

      
        System.out.println("================================");
        System.out.println("------------ Login -------------");
        System.out.println("================================");

        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Enter Username: ");
            String loginUsername = scanner.nextLine();
            System.out.print("Enter Password: ");
            String loginPassword = scanner.nextLine();

            System.out.println(app.returnLoginStatus(loginUsername, loginPassword));
            loggedIn = app.loginUser(loginUsername, loginPassword);
        }

       
        System.out.println("\nWelcome to QuickChat.");

      
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("How many messages do you want to send? ");
            try {
                numMessages = Integer.parseInt(scanner.nextLine().trim());
                if (numMessages <= 0) {
                    System.out.println("Please enter a number greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

     
        int menuChoice = 0;

        
        while (menuChoice != 3) {
            System.out.println("\n================================");
            System.out.println("           MAIN MENU            ");
            System.out.println("================================");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            try {
                menuChoice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter 1, 2, or 3.");
                continue; 
            }

           
            switch (menuChoice) {
                case 1:
                   
                    sendMessages(numMessages);
                    break;

                case 2:
                    
                    System.out.println("Coming Soon.");
                    break;

                case 3:
                   
                    System.out.println("\nTotal messages sent this session: "
                            + Message.getSentMessages().size());

                   
                    Message tempMsg = new Message();
                    System.out.println(tempMsg.printMessages());
                    System.out.println("Thank you for using QuickChat. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        scanner.close();
    }

   
    private static void sendMessages(int numMessages) {
        System.out.println("\n----- SEND MESSAGES -----");

        
        for (int i = 1; i <= numMessages; i++) {
            System.out.println("\n--- Message " + i + " of " + numMessages + " ---");

            
            Message tempMsg = new Message(); 
            String recipient = "";

            while (true) {
                System.out.print("Enter recipient cell number (e.g. +27718693002): ");
                recipient = scanner.nextLine().trim();

                String cellCheck = tempMsg.checkRecipientCell(recipient);
                System.out.println(cellCheck);

               
                if (cellCheck.contains("successfully")) {
                    break;
                }
            }

            String payload = "";

            while (true) {
                System.out.print("Enter your message (max 250 characters): ");
                payload = scanner.nextLine();

                String lengthCheck = tempMsg.checkMessageLength(payload);

                if (lengthCheck.equals("Message ready to send.")) {
                    System.out.println("Message ready to send.");
                    break;
                } else {
                   
                    System.out.println(lengthCheck);
                }
            }

            
            Message msg = new Message(i, recipient, payload);

           
            System.out.println("\n--- Message Details ---");
            System.out.println("Message ID   : " + msg.getMessageID());
            System.out.println("Message Hash : " + msg.getMessageHash());
            System.out.println("Recipient    : " + msg.getRecipient());
            System.out.println("Message      : " + msg.getMessagePayload());

        
            int sendChoice = 0;

            while (sendChoice < 1 || sendChoice > 3) {
                System.out.println("\nWhat would you like to do?");
                System.out.println("1) Send Message");
                System.out.println("2) Disregard Message");
                System.out.println("3) Store Message to send later");
                System.out.print("Choose: ");

                try {
                    sendChoice = Integer.parseInt(scanner.nextLine().trim());
                    if (sendChoice < 1 || sendChoice > 3) {
                        System.out.println("Please choose 1, 2, or 3.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter 1, 2, or 3.");
                }
            }

           
            System.out.println(result);
        }

       
        System.out.println("\n====================================");
        System.out.println("Total messages sent: " + Message.getSentMessages().size());
        System.out.println("====================================");
    }
}
