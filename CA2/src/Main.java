import javax.crypto.SecretKey;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        boolean running = true;

        while (running) {
            try {
                System.out.printf("Please select your option:%n 1. Encrypt%n 2. Decrypt%n 3. Quit%n");
                int choice = Integer.parseInt(keyboard.nextLine().trim());

                if (choice == 1) {
                    System.out.println("Enter the name of the file to encrypt:");
                    String filename = keyboard.nextLine().trim();

                    System.out.println("Enter the name of the output file:");
                    String outname = keyboard.nextLine().trim();

                    SecretKey key = AES.generateKey();
                    AES.encrypt(filename, outname, key);

                    System.out.println("Encrypted.");
                    System.out.println("SAVE THIS KEY, you need it to decrypt:");
                    System.out.println(AES.keyToString(key));

                } else if (choice == 2) {
                    System.out.println("Enter the name of the encrypted file:");
                    String filename = keyboard.nextLine().trim();

                    System.out.println("Enter the name of the output file:");
                    String outname = keyboard.nextLine().trim();

                    System.out.println("Paste your key:");
                    SecretKey key = AES.stringToKey(keyboard.nextLine());

                    AES.decrypt(filename, outname, key);
                    System.out.println("Decrypted.");

                } else if (choice == 3) {
                    System.out.println("Goodbye!");
                    running = false;

                } else {
                    System.out.println("Please enter a valid number.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, not text.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        keyboard.close();
    }
}