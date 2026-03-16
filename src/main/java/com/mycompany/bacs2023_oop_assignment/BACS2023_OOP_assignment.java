/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bacs2023_oop_assignment;
import static com.mycompany.bacs2023_oop_assignment.ItemListing.getItemCount;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class BACS2023_OOP_assignment {
    //methods for welcome page
    static public void printWelcomePage(){
        System.out.println("\nWelcome to xxx car accessories online shop");
        System.out.println("Press any key to continue");
    }
    
    
    // variable for registration
    
    
    //methods for registration
    public static void runRegisterAndLogin(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Press 1 for account registration");
        int registerChoice = scanner.nextInt();
        
        
        switch(registerChoice){
            case 1:
//                int userNum = Registration1.getUserCount();
//                user[userNum] = new Registration1();            //if userCount = 0 ,new objetct user[0] will be created
//                user[userNum].setEmail();                      //method to get email from user
//                user[userNum].setPassword();
                
            case 2:
        }
    }
    
    
    //variables for items
    static ItemListing[] item = new ItemListing[20];  //create multiple items    
    static String category1 = "Exhaust";   //set diff categories
    static String category2 = "Rim";
    static String category3 = "Tinted";
   
    //methods for items
    public static void setAllItem(){
        item[0] = new ItemListing(category1, "Flowmaster Exhaust", 599.99);
        item[1] = new ItemListing(category1, "MagnaFlow Exhaust", 399.99);
        item[2] = new ItemListing(category1, "Borla Exhaust", 799.99);
        item[3] = new ItemListing(category2, "BBS Rim", 699.99);
        item[4] = new ItemListing(category2, "HRE Rim", 1099.99);
        item[5] = new ItemListing(category2, "OZR Rim", 1499.99);
        item[6] = new ItemListing(category3, "SunBarrier Tinted", 100.00);
        item[7] = new ItemListing(category3, "Lavish Tinted", 500.00);
        item[8] = new ItemListing(category3, "V-KOOL Tinted", 500.00);
        
        
    }
    
    
    //main menu
    public static void mainMenu(){
        System.out.println("\n---------Main Menu---------");
        System.out.println("1. List all products \n2. List all categories \n3. View Cart \n4. Check Out \n5. View Purchase History \n6. View Profile \n7. Log out \n");
        System.out.print("Please enter (1 - 7) to go to different pages. ");
    }
    
    public static int mainMenuValidation(String mainMenuSelection){
        Scanner scanner = new Scanner(System.in);
        while (!mainMenuSelection.equals("1") && !mainMenuSelection.equals("2") && !mainMenuSelection.equals("3") && !mainMenuSelection.equals("4") && !mainMenuSelection.equals("5") && !mainMenuSelection.equals("6") && !mainMenuSelection.equals("7")) { // Check if the input is one of the specified numbers
                System.out.print("Please enter only numbers between (1 - 7). ");
                mainMenuSelection = scanner.nextLine();
            }
            int mainMenuSelectionInt = Integer.parseInt(mainMenuSelection);  //convert string to int
            
            return mainMenuSelectionInt;
    }
    
    public static String capitalizeString(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    
    //cart
    public static int selectItemNum(){
        Scanner scanner = new Scanner(System.in);
        int cartInput = 0;
        boolean isValid = false;
        do {
            try {
                System.out.print("Please enter number of the item to add it into your cart: ");
                cartInput = scanner.nextInt();
                if (cartInput > 0 && cartInput <= ItemListing.getItemCount()) {
                    isValid = true;
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 to 8.");
                }
            } catch (Exception ex) {
                System.out.println("Invalid input. Please enter a number between 1 to 8.");
                scanner.next(); // Clear the invalid input from the scanner
            }
        } while (!isValid);
        
        return cartInput;
    }
    
    public static int selectItemNumCat1(){
        Scanner scanner = new Scanner(System.in);
        int cartInput = 0;
        boolean isValid = false;
        do {
            try {
                System.out.print("Please enter number of the item to add it into your cart: ");
                cartInput = scanner.nextInt();
                if (cartInput > 0 && cartInput <= 3) {
                    isValid = true;
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 to 3.");
                }
            } catch (Exception ex) {
                System.out.println("Invalid input. Please enter a number between 1 to 3.");
                scanner.next(); // Clear the invalid input from the scanner
            }
        } while (!isValid);
        
        return cartInput;
    }
    
    
    
    public static int selectQuantity(){
        Scanner scanner = new Scanner(System.in);
        int qtyInput = 0;
        boolean isValid = false;
        do {
            try {
                System.out.print("Please select quantity: ");
                qtyInput = scanner.nextInt();
                if (qtyInput >= 0 && qtyInput <= 10) {
                    isValid = true;
                } else {
                    System.out.println("Invalid quantity, please enter again. ");
                }
            } catch (Exception ex) {
                System.out.println("Invalid quantity, please enter again. ");
                scanner.next(); // Clear the invalid input from the scanner
            }
        } while (!isValid);
        
        return qtyInput;
    }
    
    public static int categoryValidation(){
        Scanner scanner = new Scanner(System.in);
        boolean isValid = false;
        int categorySelect = 0;
        do {
            try {
                System.out.print("\nEnter (1 - 3) to select categories: ");
                categorySelect = scanner.nextInt();
                if (categorySelect >= 1 && categorySelect <= 3) {
                    isValid = true;
                    System.out.println("You selected category " + categorySelect);
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 and 3.");
                }
            } catch (Exception ex) {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
                scanner.next(); // Clear the invalid input from the scanner
            }
        } while (!isValid);
        
        return categorySelect;
    }
    
    
    public static void printCategory1(){
        System.out.println("Category: Exhaust");
        System.out.println("   Item Name            Price");
        System.out.println("--------------------------------");
        for (int n = 0; n < getItemCount(); n++){
            if(item[n].getCategory().equals("Exhaust")){
                String formattedPrice = String.format("RM%.2f", item[n].getUnitPrice());
                System.out.println((n+1) + ". " + item[n].getItemName() + "\t" + formattedPrice);                        
                }

            }
    }
    
    
    
    
    public static void printCategory2(){
        System.out.println("\nCategory: Rim");
        System.out.println("   Item Name            Price");
        System.out.println("--------------------------------");
        for (int n = 0; n < getItemCount(); n++){
            if(item[n].getCategory().equals("Rim")){
                String formattedPrice = String.format("RM%.2f", item[n].getUnitPrice());
                System.out.println((n-2) + ". " + item[n].getItemName() + "\t\t" + formattedPrice);                        
                }

            }
    }
    
    public static void printCategory3(){
        System.out.println("\nCategory: Tinted");
            System.out.println("   Item Name            Price");
            System.out.println("--------------------------------");
            for (int n = 0; n < getItemCount(); n++){
                if(item[n].getCategory().equals("Tinted")){
                    String formattedPrice = String.format("RM%.2f", item[n].getUnitPrice());
                    System.out.println((n-5) + ". " + item[n].getItemName() + "\t" + formattedPrice);                        
                    }

                }
    }
    
    private static void printLoginMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Please choose an option: ");
    }
    
    //main program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        setAllItem(); 
        boolean exit = false;
        boolean isAuthenticated = false;
        

        AddToCart[] cart = new AddToCart[100];
        Registration user = new Registration();
        int highestId = Registration.getHighestID();        
        for(int i = 0; i < highestId + 1; i++){
            cart[i] = new AddToCart();
        }
        
        
        printWelcomePage();
        scanner.nextLine();
        //runRegisterAndLogin();
        
        while (!exit) {
            if (!isAuthenticated) {
                printLoginMenu();  // Display the first menu

                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        user.register();  // Register new user
                        highestId = Registration.getHighestID();
                        cart[highestId] = new AddToCart();
                        break;
                    case "2":
                        Registration.login();  // User login, returns true if successful
                        isAuthenticated = Registration.isIsAuthenticated();

                        if (isAuthenticated) {
                            System.out.println("Login successful! Redirecting to main menu...");
                        }
                        break;
                    case "3":
                        exit = true;  // Exit the program
                        System.out.println("Exiting the program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            }    
            else if (!exit && !isAuthenticated) {
                System.out.println("Do you want to continue? (yes/no)");
                String continueChoice = scanner.nextLine();
                if (continueChoice.equalsIgnoreCase("no")) {
                    exit = true;
                }
            }
            else{ 
                        //test
        System.out.println("ID is: " + Registration.getLoggedInID());
        
        //diff selection
        
        String addToCartSelect;
        String anotherCartSelect;
        String checkOutSelect;
        if (isAuthenticated) {
            boolean isDone = false;
        while (!isDone) {
            mainMenu();
        
            //validation
            String mainMenuSelection = scanner.nextLine();
        
        
            switch(mainMenuValidation(mainMenuSelection)){
            case 1:
                ItemListing.listAllItem();
                do{
                    System.out.print("Do you want to add item to cart? (Y/N): ");
                    addToCartSelect = scanner.nextLine();
                    addToCartSelect = capitalizeString(addToCartSelect);
                    if(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"))
                        System.out.println("Invalid input. Please enter only (Y/N)");
                }while(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"));
                
                if(addToCartSelect.equals("Y")){
                    
                    do{
                        int itemNum = selectItemNum();
                        int itemQty = selectQuantity();
                        System.out.println("");
                        cart[Registration.getLoggedInID()].addItemToCart(item[itemNum - 1], itemQty);
                        cart[Registration.getLoggedInID()].displayCartItems();
                        System.out.println("");
                    
                        do{
                            System.out.print("Do you want to add another item? (Y/N): ");
                            anotherCartSelect = scanner.nextLine();
                            anotherCartSelect = capitalizeString(anotherCartSelect);
                        }while(!anotherCartSelect.equals("Y")  && !anotherCartSelect.equals("N"));
                            
                        if (anotherCartSelect.equals("Y"))    
                            ItemListing.listAllItem();
                        else
                            break;
                    }while(anotherCartSelect.equals("Y"));

                    
                }else{
                    break;
                }
                break;   
                
            case 2:
                ItemListing.listAllCategories();
                switch(categoryValidation()){
                    case 1:
                        printCategory1();
                        do{
                            System.out.print("\nDo you want to add item to cart? (Y/N): ");
                            addToCartSelect = scanner.nextLine();
                            addToCartSelect = capitalizeString(addToCartSelect);
                            if(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"))
                                System.out.println("Invalid input. Please enter only (Y/N)");
                        }while(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"));
                        
                        if(addToCartSelect.equals("Y")){
                    
                            do{
                                int itemNum = selectItemNumCat1();
                                int itemQty = selectQuantity();
                                System.out.println("");
                                cart[Registration.getLoggedInID()].addItemToCart(item[itemNum - 1], itemQty);
                                cart[Registration.getLoggedInID()].displayCartItems();
                                System.out.println("");

                                do{
                                    System.out.print("Do you want to add another item? (Y/N): ");
                                    anotherCartSelect = scanner.nextLine();
                                    anotherCartSelect = capitalizeString(anotherCartSelect);
                                }while(!anotherCartSelect.equals("Y")  && !anotherCartSelect.equals("N"));

                                if (anotherCartSelect.equals("Y"))    
                                    printCategory1();
                                else
                                    break;
                            }while(anotherCartSelect.equals("Y"));

                    
                        }
                        
                        break;

                    case 2: 
                        printCategory2();
                        do{
                            System.out.print("\nDo you want to add item to cart? (Y/N): ");
                            addToCartSelect = scanner.nextLine();
                            addToCartSelect = capitalizeString(addToCartSelect);
                            if(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"))
                                System.out.println("Invalid input. Please enter only (Y/N)");
                        }while(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"));
                        
                        if(addToCartSelect.equals("Y")){
                    
                            do{
                                int itemNum = selectItemNumCat1();
                                int itemQty = selectQuantity();
                                System.out.println("");
                                cart[Registration.getLoggedInID()].addItemToCart(item[itemNum + 2], itemQty);
                                cart[Registration.getLoggedInID()].displayCartItems();
                                System.out.println("");

                                do{
                                    System.out.print("Do you want to add another item? (Y/N): ");
                                    anotherCartSelect = scanner.nextLine();
                                    anotherCartSelect = capitalizeString(anotherCartSelect);
                                }while(!anotherCartSelect.equals("Y")  && !anotherCartSelect.equals("N"));

                                if (anotherCartSelect.equals("Y"))    
                                    printCategory2();
                                else
                                    break;
                            }while(anotherCartSelect.equals("Y"));

                    
                        }
                        break;
                   
                    case 3:
                        printCategory3();
                        do{
                            System.out.print("\nDo you want to add item to cart? (Y/N): ");
                            addToCartSelect = scanner.nextLine();
                            addToCartSelect = capitalizeString(addToCartSelect);
                            if(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"))
                                System.out.println("Invalid input. Please enter only (Y/N)");
                        }while(!addToCartSelect.equals("Y")  && !addToCartSelect.equals("N"));
                        
                        if(addToCartSelect.equals("Y")){
                    
                            do{
                                int itemNum = selectItemNumCat1();
                                int itemQty = selectQuantity();
                                System.out.println("");
                                cart[Registration.getLoggedInID()].addItemToCart(item[itemNum + 5], itemQty);
                                cart[Registration.getLoggedInID()].displayCartItems();
                                System.out.println("");

                                do{
                                    System.out.print("Do you want to add another item? (Y/N): ");
                                    anotherCartSelect = scanner.nextLine();
                                    anotherCartSelect = capitalizeString(anotherCartSelect);
                                }while(!anotherCartSelect.equals("Y")  && !anotherCartSelect.equals("N"));

                                if (anotherCartSelect.equals("Y"))    
                                    printCategory3();
                                else
                                    break;
                            }while(anotherCartSelect.equals("Y"));

                    
                        }
                        break;

                    }
                break;
                
                
            case 3:
                System.out.println("");
                System.out.println("------------------------");
                cart[Registration.getLoggedInID()].displayCartItems();
                System.out.println("------------------------");
                System.out.printf("Total price: RM%.2f%n%n", cart[Registration.getLoggedInID()].calculateTotalPrice());
                
                if(!cart[Registration.getLoggedInID()].cartEmty()){
                   do{
                    System.out.print("\nDo you want to check out? (Y/N): ");
                    checkOutSelect = scanner.nextLine();
                    checkOutSelect = capitalizeString(checkOutSelect);
                    if(!checkOutSelect.equals("Y")  && !checkOutSelect.equals("N"))
                        System.out.println("Invalid input. Please enter only (Y/N)");
                    }while(!checkOutSelect.equals("Y")  && !checkOutSelect.equals("N"));
                
                    if(checkOutSelect.equals("Y")){
                        cart[Registration.getLoggedInID()].displayInvoice();
                    } 
                }
                    
                break;
                
            case 4:
                cart[Registration.getLoggedInID()].displayInvoice();
                cart[Registration.getLoggedInID()].saveInvoice();
                break;
            
            
            case 5:
                AddToCart.printInvoiceForLoggedInUser();
                break;
               
                
            case 6:
                Registration.displayUserDetails();
                String editProfileSelect;
                do{
                    System.out.print("\nDo you want to edit your profile? (Y/N): ");
                    editProfileSelect = scanner.nextLine();
                    editProfileSelect = capitalizeString(editProfileSelect);
                    if(!editProfileSelect.equals("Y")  && !editProfileSelect.equals("N"))
                        System.out.println("Invalid input. Please enter only (Y/N)");
                }while(!editProfileSelect.equals("Y")  && !editProfileSelect.equals("N"));
                
                if(editProfileSelect.equals("Y"))
                    Registration.editProfile();
                
                break;
                
            
            case 7:
                // Logout functionality
                isDone = true;
                isAuthenticated = false;  // Clear authentication state
                System.out.println("You are now logged out. You can log in again.");
                break;
                
            }
            
            
            
        }
        }
        
        
        

        
        
        }    
    }
    }
}
