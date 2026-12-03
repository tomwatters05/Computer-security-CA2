import java.util.Scanner;

public class menuUtil {

    //Reusable menu display method
    public static void displayMenu(String[] menuOptions, String menuTitle) {
        System.out.println(menuTitle);
        System.out.println("Please choose from one of the following menu options: ");
        for (String option: menuOptions){
            System.out.println(option);
        }
    }

    //method to get user choice from a menu
    public static int getMenuChoice(int numOptions){
        Scanner keyboard = new Scanner(System.in);
        int choice = keyboard.nextInt();
        while (choice < 0 || choice >= numOptions) {
            System.out.printf("Please enter a valid option (1-%d)\n", numOptions);
            choice = keyboard.nextInt();
        }
        return choice;
    }

}