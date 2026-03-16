package Boundary;

import java.util.Scanner;

public class JobUI {
    
    public void JobMenu(){
        System.out.println("\nJOB MANAGEMENT MENU");
        System.out.println("1. List all jobs");
        System.out.println("2. Add job");
        System.out.println("3. Update job detail");
        System.out.println("4. Delete job");
        System.out.println("5. Search");
        System.out.println("6. Report for jobs");
        System.out.println("0. Exit");
    }
    
    public static double getValidDoubleInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                // Try to parse the input as a double
                double value = Double.parseDouble(input);
                return value;
            } catch (NumberFormatException e) {
                // If parsing fails, show error and try again
                System.out.println("Invalid input! Please enter a valid number (e.g., 123.45).");
            }
        }
    }
}