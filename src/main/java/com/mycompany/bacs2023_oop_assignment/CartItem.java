/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bacs2023_oop_assignment;

/**
 *
 * @author User
 */
public class CartItem {
    private ItemListing item;
    private int quantity;

    public CartItem(ItemListing item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public ItemListing getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    // Method to display cart item details
    public void displayCartItem() {
        System.out.println(item.getItemName() + " : RM" + item.getUnitPrice() + " x " + quantity);
    }
    
    public void displayInvoice() {
        System.out.printf("%-20s %10s %15s\n", 
                              item.getItemName(), 
                              quantity, 
                              item.getUnitPrice());
    }
    
    
    public double getTotalPrice() {
        return item.getUnitPrice() * quantity;
    }
    
    public String displayInvoiceString() {
        return String.format("%-20s %10d %15s\n", item.getItemName(), quantity, String.format("RM%.2f", item.getUnitPrice()));
    }
}
