/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bacs2023_oop_assignment;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Cart {
    private List<String> cartItemName;
    private List<String> cartItemCategory;
    private List<Integer> itemQuantity;
    private List<Double> cartUnitPrice;
    private double totalPrice;
    private static int cartCount;
    private static int cartItemCount;
    
    public Cart(){
        this.cartItemName = new ArrayList<>();
        this.cartItemCategory = new ArrayList<>();
        this.itemQuantity = new ArrayList<>();
        this.cartUnitPrice = new ArrayList<>();
        this.totalPrice = 0.0;
        cartCount++;
    }

    public void addCartItem(String cartItemName, String cartItemCategory, int itemQuantity, double cartUnitPtice) {
        this.cartItemName.add(cartItemName);
        this.cartItemCategory.add(cartItemCategory);
        this.itemQuantity.add(itemQuantity);
        this.cartUnitPrice.add(cartUnitPtice);
        this.totalPrice += itemQuantity * cartUnitPtice;
        cartItemCount++;
    }
    
    public void addItemQuantity(int i , int itemQuantity){
        i = this.itemQuantity.get(i) + itemQuantity;
    }

     public List<String> getCartItemName() {
        return cartItemName;
    }

    public List<String> getCartItemCategory() {
        return cartItemCategory;
    }

    public List<Integer> getItemQuantity() {
        return itemQuantity;
    }

    public List<Double> getCartUnitPrice() {
        return cartUnitPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public static int getCartCount() {
        return cartCount;
    }
    
    public static int getCartItemCount(){
        return cartItemCount;
    }

    
    public String printItemNameOnly(int index) {
       return cartItemName.get(index);
    }
    
    
    
    
    //test
    public void printItemDetails(int index) {
        if (index >= 0 && index < cartItemName.size()) {
            System.out.println("Item: " + cartItemName.get(index));
            System.out.println("Category: " + cartItemCategory.get(index));
            System.out.println("Quantity: " + itemQuantity.get(index));
            System.out.println("Unit Price: " + cartUnitPrice.get(index));
        } else {
            System.out.println("Invalid index");
        }
    }
    
    
    
}
