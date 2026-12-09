import javax.crypto.SecretKey;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        boolean x = true;
        while (x == true) {
            try {
                System.out.printf("please select your options %n 1. encrypt %n 2. decrypt %n 3. Quit application.");
                int choice = keyboard.nextInt();
                SecretKey key = AES.generateKey();
                System.out.println(key);
                if (choice == 1) {
                    System.out.println("please enter the name of your text file.");
                    String filename = keyboard.nextLine();
                    AES.encrypt(filename, "test.txt.enc", key);
                    System.out.println("Encrypted.");
                } else if (choice == 2) {
                    System.out.println("please enter the name of your text file.");
                    String filename = keyboard.nextLine();
                    AES.decrypt(filename, "test.decrypted.txt", key);
                    System.out.println("Decrypted.");
                } else if (choice == 3) {
                    System.out.println("byeeeeeeee");
                    x = false;
                } else {
                    System.out.println("please enter a valid number");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static boolean isValidFile(String filename) {
        if (filename.isEmpty()) {
            return false;
        }
        File file = new File(filename);
        return file.exists() && file.isFile() && file.canRead();
    }
}