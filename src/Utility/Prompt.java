
package Utility;

import java.util.Scanner;

public class Prompt {
    
    public static void waitForEnter(Scanner scanner) {
        System.out.print("\nPress enter to continue...");
        scanner.nextLine();
    }
}
