
package Utility;
import java.util.Scanner;

public class Validation {
    static Scanner scanner = new Scanner(System.in);
    
    public static int getValidInteger(int min, int max, String prompt) {    
        int userInput;
        while (true) {
            try {
                System.out.print(prompt);
                userInput = Integer.parseInt(scanner.nextLine());
                if (userInput >= min && userInput <= max) {
                    return userInput; // Return valid input
                } else {
                    System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a valid option.");
            }
        }
    }
    
    public static int getValidInteger(String prompt) {    
        int userInput;
        while (true) {
            try {
                System.out.print(prompt);
                userInput = Integer.parseInt(scanner.nextLine());
                return userInput;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a valid input.");
            }
        }
    }
    
}
