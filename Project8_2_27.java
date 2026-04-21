
package activities;

import java.util.Scanner;
import java.text.DecimalFormat;
public class Project8_2_27 
{
    
    static Scanner input = new Scanner (System.in);
    static DecimalFormat twodec = new DecimalFormat("0.00");
    public static void main (String[]args)
    {
        Scanner input = new Scanner (System.in);
        
        
        int eventType = getEventType();
        double basePrice = getBasePrice(eventType);
        int seatingCategory = getSeatingCategory();
        double seatingPrice = computeSeatingPrice(basePrice, seatingCategory);
        System.out.print("Amount of Tickets  :    ");
        int amount = input.nextInt();
        double totalPrice = computeTotalPrice(seatingPrice, amount);
        displaySummary(eventType, seatingCategory, amount, totalPrice);
    }//end of main
     public static int getEventType()
     {
        int eventType;
        System.out.println("Event Type");
        System.out.println("[1] Concert");
        System.out.println("[2] Sport Event");
        System.out.println("[3] Theater Play");
        System.out.println("[4] Movie Screening");
        System.out.println("-----------------------------");
        System.out.print("Event Type  :    ");
        eventType = input.nextInt(); 

        return eventType;
     }   
     
    public static double getBasePrice(int eventType) 
     {

        double basePrice = 0; 
        if (eventType == 1) {
            basePrice = 3500.00;
        } else if (eventType == 2) {
            basePrice = 1200.00;
        } else if (eventType == 3) {
            basePrice = 1000.00;
        } else if (eventType == 4) {
            basePrice = 350.00;
        } else {
            System.out.println("Invalid Event Type.");
        }

        return basePrice;
     } 
        
     public static int getSeatingCategory()
     {
        int seatingCategory;
        System.out.println("Seating Category");
        System.out.println("[1] Front Rows/Premium Seats");
        System.out.println("[2] Regular Seating");
        System.out.println("[3] General Admission");
        System.out.println("-----------------------------");
        System.out.print("Seating Category  :    ");
        seatingCategory = input.nextInt();
        
        return seatingCategory;
     }
        
     public static double computeSeatingPrice(double basePrice, int seatingCategory) 
    {

        double seatingPrice = 0; 

        if (seatingCategory == 1) {
            seatingPrice = basePrice + 800.00;
        } else if (seatingCategory == 2) {
            seatingPrice = basePrice + 300.00;
        } else if (seatingCategory == 3) {
            seatingPrice = basePrice;
        } else {
            System.out.println("Invalid Seating Category.");
        }

        return seatingPrice;  
    }
     
     public static double computeTotalPrice(double pricePerTicket, int amount) 
    {

    double totalPrice = 0; 
    double discountPercentage = 0;

    if (amount <= 2) {
        discountPercentage = 0;
    } else if (amount >= 3|| amount <= 5  ) {
        discountPercentage = 0.05;
    } else if (amount >= 6|| amount <= 10) {
        discountPercentage = 0.10;
    } else if (amount > 10) {
        discountPercentage = 0.15;
    } else {
        System.out.println("Invalid amount of tickets.");
        
    }

    totalPrice = amount * pricePerTicket;
    double discountAmount = totalPrice * discountPercentage;
    totalPrice = totalPrice - discountAmount;

    return totalPrice; 
    }
     
    public static void displaySummary(int eventType, int seatingCategory, double amount, double totalPrice) 
    {
    System.out.println("\n==== SUMMARY ====");
    System.out.println("Event Type: " + eventType);
    System.out.println("Seating Category: " + seatingCategory);
    System.out.println("Amount of Tickets: " + amount);
    System.out.println("Total Price: " + twodec.format(totalPrice));
    }

     
     
     
}

     
         
     

             
        
        
        
        
        
        
        
        
        


    
    

        