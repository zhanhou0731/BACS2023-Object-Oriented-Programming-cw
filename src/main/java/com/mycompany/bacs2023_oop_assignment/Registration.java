/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bacs2023_oop_assignment;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Registration {
    private int id;       // User ID
    private String email;
    private String password;
    private String name;
    private String phoneNum;
    private String address;
    private static final String FILE_PATH = "users.txt"; // File to store user data
    private static boolean isAuthenticated = false;
    private static int highestID = 0;
    private static int nextUserId;
    private static int loggedInID;

    private static ArrayList<Registration> registeredUsers = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);

    // Constructors
    public Registration() {
        this.email = "";
        this.password = "";
        this.name = "";
        this.phoneNum = "";
        this.address = "";
    }

    public Registration(int id, String email, String password, String name, String phoneNum, String address) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
        this.phoneNum = phoneNum;
        this.address = address;
    }

    // Set email
    public void setEmail() {
        boolean isValid = false;
        do {
            try {
                System.out.print("Please enter your email: ");
                this.email = scanner.nextLine();
                isValid = true;
            } catch (Exception ex) {
                System.out.println("Something went wrong.");
            }
        } while (!isValid);
    }

    public String getEmail() {
        return email;
    }

    // Set password
    public void setPassword() {
        String confirmPassword;
        do {
            System.out.print("Please set your password: ");
            this.password = scanner.nextLine();

            System.out.print("Please confirm your password: ");
            confirmPassword = scanner.nextLine();

            if (!password.equals(confirmPassword)) {
                System.out.println("Passwords do not match. Please try again.\n");
            }
        } while (!password.equals(confirmPassword));

        System.out.println("Password successfully validated!");
    }

    // Registration user and save to file
    public void register() {
        loadUsersFromFile(); // Load existing users first
        
        this.id = nextUserId; // Assign the next available ID
        setEmail();
        setPassword();
        
        System.out.print("Please enter your name: ");
        this.name = scanner.nextLine();
        
        System.out.print("Please enter your phone number: ");
        this.phoneNum = scanner.nextLine();
        
        System.out.print("Please enter your address: ");
        this.address = scanner.nextLine();
        
        // Add to the list of registered users
        registeredUsers.add(new Registration(this.id, this.email, this.password, this.name, this.phoneNum, this.address));
        
        // Save the user to the file
        saveUserToFile(this.id, this.email, this.password, this.name, this.phoneNum, this.address);
        
        System.out.println("User registration successful!\n");
        nextUserId++; // Increment to the next available ID for future registrations
    }


    // Save user details to file
    private void saveUserToFile(int id, String email, String password, String name, String phoneNum, String address) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(id + "|" + email + "|" + password + "|" + name + "|" + phoneNum + "|" + address);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }


    // Load users from the file during login
    public static void loadUsersFromFile() {
        registeredUsers.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            int highestId = -1; // Track the highest user ID

            while ((line = reader.readLine()) != null) {
                String[] userDetails = line.split("\\|");
                int userId = Integer.parseInt(userDetails[0]);
                registeredUsers.add(new Registration(userId, userDetails[1], userDetails[2], userDetails[3], userDetails[4], userDetails[5]));
                if (userId > highestId) {
                    highestId = userId; // Update highest ID found
                }
            }

            // Set the new ID for the next registration
            Registration.nextUserId = highestId + 1;

        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }

    // Login function
    public static void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        isAuthenticated = false;

        // Load the users from the file before validating
        loadUsersFromFile();
        
        // Validate user credentials
        for (Registration user : registeredUsers) {
            if (user.getEmail().equals(email) && user.password.equals(password)) {
                isAuthenticated = true;
                System.out.println("Login successful! Welcome, " + user.name);
                loggedInID = user.id;
                break;
            }
        }
        
        if (!isAuthenticated) {
            System.out.println("Invalid email or password. Please try again.");
        }
     
    }

    public static boolean isIsAuthenticated() {
        return isAuthenticated;
    }

    public static int getLoggedInID() {
        return loggedInID;
    }

    public static int getHighestID() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            int highestId = -1; // Track the highest user ID

            while ((line = reader.readLine()) != null) {
                String[] userDetails = line.split("\\|");
                int userId = Integer.parseInt(userDetails[0]);
                registeredUsers.add(new Registration(userId, userDetails[1], userDetails[2], userDetails[3], userDetails[4], userDetails[5]));
                if (userId > highestId) {
                    highestId = userId; // Update highest ID found
                    highestID = highestId;
                }
            }
        } catch (IOException e) {
            System.out.println("");
            highestID = 0;
        }
        return highestID;
    }

    // Method to edit user profile information
    public static void editProfile() {
        if (!isAuthenticated) {
            System.out.println("You need to log in to edit your profile.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        int choice;

        // Loop until the user provides a valid choice
        while (true) {
            System.out.println("Choose an option to update:");
            System.out.println("1. Change name");
            System.out.println("2. Change phone number");
            System.out.println("3. Change address");
            System.out.print("Your choice: ");

            try {
                choice = scanner.nextInt(); // Try to read an integer
                scanner.nextLine(); // Consume the newline character

                // Validate the choice
                if (choice >= 1 && choice <= 3) {
                    break; // Exit the loop if the choice is valid
                } else {
                    System.out.println("Invalid choice. Please enter 1, 2 or 3.");
                }
            } catch (Exception ex) {
                System.out.println("Invalid input. Please enter a number.\n");
                scanner.nextLine(); // Clear the invalid input
            }
        }

        // Handle the valid choice
        switch (choice) {
            case 1:
                System.out.print("Enter your new name: ");
                String newName = scanner.nextLine();
                updateUserDetails("name", newName);
                break;
            case 2:
                System.out.print("Enter your new phone number: ");
                String newPhoneNum = scanner.nextLine();
                updateUserDetails("phoneNum", newPhoneNum);
                break;
            case 3:
                System.out.print("Enter your new address: ");
                String newAddress = scanner.nextLine();
                updateUserDetails("address", newAddress);
                break;
            default:
                // This case is theoretically unreachable due to the validation above
                break;
        }
}

    // Method to update user details and persist changes
    private static void updateUserDetails(String field, String newValue) {
        boolean userFound = false;

        // Find the user in the registeredUsers list
        for (Registration user : registeredUsers) {
            if (user.id == loggedInID) {
                // Update the corresponding field
                switch (field) {
                    case "name":
                        user.name = newValue;
                        break;
                    case "phoneNum":
                        user.phoneNum = newValue;
                        break;
                    case "address":
                        user.address = newValue;
                        break;
                }
                userFound = true;
                break;  // User found, no need to continue searching
            }
        }

        if (userFound) {
            // Rewrite the file with the updated data (only once)
            rewriteUserFile();
            System.out.println("Your " + field + " has been updated successfully.");
        } else {
            System.out.println("User not found. Unable to update details.");
        }
}
    
    // Method to save all user data back to the file
    private static void rewriteUserFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, false))) { // 'false' ensures overwrite
            for (Registration user : registeredUsers) {
                writer.write(user.id + "|" + user.email + "|" + user.password + "|" + user.name + "|" + user.phoneNum + "|" + user.address);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
}
    
    public static void displayUserDetails() {
        // Check if user is authenticated
        if (!isAuthenticated) {
            System.out.println("You need to log in to view user details.");
            return;
        }

        // Find the currently logged-in user
        for (Registration user : registeredUsers) {
            if (user.id == loggedInID) {
                // Display user details except for the password
                System.out.println("User Details:");
                System.out.println("ID: " + user.id);
                System.out.println("Email: " + user.email);
                System.out.println("Name: " + user.name);
                System.out.println("Phone Number: " + user.phoneNum);
                System.out.println("Address: " + user.address);
                break; // Once found, exit the loop
            }
        }
    }
}
