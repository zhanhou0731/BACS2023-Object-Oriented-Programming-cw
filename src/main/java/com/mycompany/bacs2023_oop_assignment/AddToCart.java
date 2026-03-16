/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bacs2023_oop_assignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;
/**
 *
 * @author User
 */


public class AddToCart {
    private List<CartItem> cartItems; // Store CartItem objects
    
    // Constructor initializes an empty cart
    public AddToCart() {
        cartItems = new ArrayList<>();
    }
    
    // Method to add an item with quantity to the cart
    public void addItemToCart(ItemListing item, int quantity) {
        boolean itemExists = false;
        
        // Check if the item is already in the cart
        for (CartItem cartItem : cartItems) {
            if (cartItem.getItem().equals(item)) {
                // If item exists, update the quantity
                cartItem.setQuantity(cartItem.getQuantity() + quantity);
                itemExists = true;
                System.out.println(item.getItemName() + " quantity updated in the cart.");
                break;
            }
        }

        // If item does not exist, add it as a new CartItem
        if (!itemExists) {
            cartItems.add(new CartItem(item, quantity));
            System.out.println("[" + item.getItemName()+ "]" + " added successfully. Quantity: " + quantity);
        }
    }
    
    // Method to remove an item from the cart
    public void removeItemFromCart(ItemListing item) {
        CartItem itemToRemove = null;

        // Find the item in the cart
        for (CartItem cartItem : cartItems) {
            if (cartItem.getItem().equals(item)) {
                itemToRemove = cartItem;
                break;
            }
        }

        // Remove the item if it exists
        if (itemToRemove != null) {
            cartItems.remove(itemToRemove);
            System.out.println(item.getItemName() + " removed from the cart.");
        } else {
            System.out.println("Item not in the cart.");
        }
    }
    
    // Method to display items in the cart
    public void displayCartItems() {
        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("Items in your cart:");
            for (CartItem cartItem : cartItems) {
                cartItem.displayCartItem();
            }
        }
    }
    
    public boolean cartEmty(){        
        return cartItems.isEmpty();
    }
    
    // Method to clear the cart
    public void clearCart() {
        cartItems.clear();
        System.out.println("Cart has been cleared.");
    }
    
    public void doneCheckOut() {
        cartItems.clear();
    }
    
    
    public double calculateTotalPrice() {
        double totalPrice = 0.0;
        for (CartItem cartItem : cartItems) {
            totalPrice += cartItem.getTotalPrice();
        }
        return totalPrice;
    }
    
    public double calculateTotalPriceWithTax() {
        double totalPrice = 0.0;
        for (CartItem cartItem : cartItems) {
            totalPrice += cartItem.getTotalPrice();
        }
        return totalPrice * 1.06;
    }
    
    public double calculateTax() {
        double totalPrice = 0.0;
        for (CartItem cartItem : cartItems) {
            totalPrice += cartItem.getTotalPrice();
        }
        return totalPrice * 0.06;
    }
    
    
    public void displayInvoice() {
        Scanner scanner = new Scanner(System.in);
    if (cartItems.isEmpty()) {
        System.out.println("Your cart is empty.");
        System.out.println("Enter any value to go back to main menu. ");
        scanner.nextLine();
    } else {
        System.out.println("\n\nInvoice");
        System.out.println("---------------------------------------------------");
        System.out.printf("%-20s %10s %15s\n", "Item", "Quantity", "Price");
        System.out.println("---------------------------------------------------");
        for (CartItem cartItem : cartItems) {
            cartItem.displayInvoice(); 
        }
        System.out.println("---------------------------------------------------");
        String formattedTotalPrice = String.format("RM%.2f", calculateTotalPrice());
        System.out.printf("%-20s %10s %15s\n", "Amount", "", formattedTotalPrice);
        String formattedServiceTax = String.format("RM%.2f", calculateTax());
        System.out.printf("%-20s %10s %15s\n", "Service Tax (6%)", "", formattedServiceTax);
        System.out.println("---------------------------------------------------");
        String formattedTotalPriceWithTax = String.format("RM%.2f", calculateTotalPriceWithTax());
        System.out.printf("%-20s %10s %15s\n", "Total", "", formattedTotalPriceWithTax);
        
        
        // Prompt for payment method
        
        // Prompt for last 4 digits of bank card
        String cardLast4Digits = "";
        do {
            System.out.print("\nEnter the last 4 digits of your bank card: ");
            cardLast4Digits = scanner.nextLine();
            if(cardLast4Digits.length() != 4 || !cardLast4Digits.matches("\\d{4}"))
                System.out.println("Please enter only 4 digit number.");
        } while (cardLast4Digits.length() != 4 || !cardLast4Digits.matches("\\d{4}"));
        
        // Prompt for CVV
        String cvv = "";
        do {
            System.out.print("Enter the 3-digit CVV: ");
            cvv = scanner.nextLine();
            if(cvv.length() != 3 || !cvv.matches("\\d{3}"))
                System.out.println("Invalid cvv, please enter again.");
        } while (cvv.length() != 3 || !cvv.matches("\\d{3}"));
        
        // Confirm payment details
        System.out.println("\nProcessing payment...");
        System.out.println("Card: **** **** **** " + cardLast4Digits);
        System.out.println("CVV: " + cvv);
        
        // Simulate successful payment
        System.out.println("Payment successful. Thank you for your purchase!");
        generateInvoiceString();
        doneCheckOut();
    }
}
    
   public void saveInvoice() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("history.txt", true))) { // 'true' appends to the file
            writer.write(Registration.getLoggedInID() + "|" + generateInvoiceString());  // Save invoice details along with the logged-in user ID
            writer.newLine();
            System.out.println("Invoice saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving invoice: " + e.getMessage());
        }
    } 
   
   public static void viewOrderHistory() {
        if (!Registration.isIsAuthenticated()) {
            System.out.println("You need to log in to view your order history.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("history.txt"))) {
            String line;
            boolean hasOrders = false;

            System.out.println("Your Order History:");
            int loggedInUserId = Registration.getLoggedInID(); // Get the logged-in user ID

            // Read the order history from the file
            while ((line = reader.readLine()) != null) {
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] orderDetails = line.split("\\|");

                // Ensure we have both userId and order detail in the line
                if (orderDetails.length < 2) {
                    System.out.println("Order data is incomplete for line: " + line);
                    continue; // Skip this line if it's improperly formatted
                }

                try {
                    int userId = Integer.parseInt(orderDetails[0]);

                    // Check if the order belongs to the logged-in user
                    if (userId == loggedInUserId) {
                        hasOrders = true;
                        // Print order details for this user's order
                        System.out.println("Order: " + orderDetails[1]);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error processing order data: " + e.getMessage());
                }
            }

            // If no orders were found for the user
            if (!hasOrders) {
                System.out.println("You have no order history.");
            }

        } catch (IOException e) {
            System.out.println("Error reading order history: " + e.getMessage());
        }
}

    public String generateInvoiceString() {
        StringBuilder invoice = new StringBuilder();

        invoice.append("\n\nInvoice\n");
        invoice.append("---------------------------------------------------\n");
        invoice.append(String.format("%-20s %10s %15s\n", "Item", "Quantity", "Price"));
        invoice.append("---------------------------------------------------\n");

        for (CartItem cartItem : cartItems) {
            // Assuming `displayInvoice` prints item details, 
            // modify it to return a string and use it here:
            invoice.append(cartItem.displayInvoiceString());
        }

        invoice.append("---------------------------------------------------\n");

        String formattedTotalPrice = String.format("RM%.2f", calculateTotalPrice());
        invoice.append(String.format("%-20s %10s %15s\n", "Amount", "", formattedTotalPrice));

        String formattedServiceTax = String.format("RM%.2f", calculateTax());
        invoice.append(String.format("%-20s %10s %15s\n", "Service Tax (6%)", "", formattedServiceTax));

        invoice.append("---------------------------------------------------\n");

        String formattedTotalPriceWithTax = String.format("RM%.2f", calculateTotalPriceWithTax());
        invoice.append(String.format("%-20s %10s %15s\n", "Total", "", formattedTotalPriceWithTax));

        return invoice.toString();
 }
    public static void printInvoiceForLoggedInUser() {
     String loggedInID = Integer.toString(Registration.getLoggedInID());  // Get logged in ID
     try {
         BufferedReader reader = new BufferedReader(new FileReader("history.txt"));
         String line;
         boolean found = false;
         while ((line = reader.readLine()) != null) {
             String[] parts = line.split("\\|");  // Split by the '|' delimiter
             if (parts[0].equals(loggedInID)) {   // Compare ID with logged-in ID
                 System.out.println("Invoice for user " + loggedInID + ":");
                 for (int i = 1; i < parts.length; i++) {
                     System.out.println(parts[i]);  // Print invoice details
                 }
                 found = true;
                 break;
             }
         }
         if (!found) {
             System.out.println("No invoice found for user " + loggedInID);
         }
         reader.close();
     } catch (IOException e) {
         e.printStackTrace();
     }
 }


}
