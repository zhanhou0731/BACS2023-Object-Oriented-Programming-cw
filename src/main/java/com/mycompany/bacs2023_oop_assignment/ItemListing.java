/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bacs2023_oop_assignment;
import static com.mycompany.bacs2023_oop_assignment.BACS2023_OOP_assignment.item;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class ItemListing {
    private String category;
    private String itemName;
    private double unitPrice;
    private static int itemCount;
    
    
    ItemListing(){
        this.category = "";
        this.itemName = "";
        this.unitPrice = 0.0;
        itemCount++;
    }
    
    ItemListing(String category, String itemName, double unitPrice){
        this.category = category;
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        itemCount++;
    }
    
    public void setItemName(String itemName){
        this.itemName = itemName;
    }
    
    public String getItemName(){
        return itemName;
    }
    
    public void setCategory(String category){
        this.category = category;
    }
    
    public String getCategory(){
        return category;
    }
    
    
    public void setUnitPrice(double unitPrice){
        this.unitPrice = unitPrice;
    }
    
    
    public double getUnitPrice(){
        return unitPrice;
    }
    
    public static int getItemCount(){
        return itemCount;
    }
    
    
    public static void listAllItem(){
    System.out.println("   Item Name                        Price");
    System.out.println("--------------------------------------------");
        for (int n = 0; n < getItemCount(); n++){
            String formattedPrice = String.format("RM%.2f", item[n].getUnitPrice());
            // Aligning the item names to a width of 30 characters and prices to 10 characters
            System.out.printf("%d. %-30s %10s%n", (n + 1), item[n].getItemName(), formattedPrice);
        }        
    }
    
    public static void listAllItemA(){
        System.out.println("   Item Name    Price");
        System.out.println("--------------------------");
        for (int n = 0; n < getItemCount(); n++){
            String formattedPrice = String.format("RM%.2f", item[n].getUnitPrice());
            System.out.println((n+1) + ". " + item[n].getItemName() + "\t" + formattedPrice);
            }        
        }
    
    
    public static void listAllCategories() {
        System.out.println("\nCategories");
        System.out.println("-------------");
        System.out.println("1. Exhaust");
        System.out.println("2. Rim");
        System.out.println("3. Tinted");
        
    }    
    

    
}
