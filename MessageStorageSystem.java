import java.io.*;
import java.util.Scanner;

public class MessageStorageSystem {
    private static final String FILENAME = "messages.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("----------- Message Storage & Retrieval System -----------");
            System.out.println("1. Write a new message");
            System.out.println("2. Read all messages");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    writeMessage(sc);
                    break;
                case 2:
                    readMessages();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    // Write message using Character Stream
    private static void writeMessage(Scanner sc) {
        System.out.print("Enter your message: ");
        String message = sc.nextLine();

        try (FileWriter fw = new FileWriter(FILENAME, true)) { // append mode
            fw.write(message + System.lineSeparator());
            System.out.println("Message saved successfully!");
        } catch (IOException e) {
            System.out.println("Error writing message: " + e.getMessage());
        }
    }

    // Read messages using Character Stream
    private static void readMessages() {
        System.out.println("Messages in file:");
        try (FileReader fr = new FileReader(FILENAME);
             BufferedReader br = new BufferedReader(fr)) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No messages found.");
        } catch (IOException e) {
            System.out.println("Error reading messages: " + e.getMessage());
        }
    }
}
