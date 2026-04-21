package activities;

import java.util.Scanner;
import java.text.DecimalFormat;

public class TicketSalesComputation 
{
    
    static Scanner input = new Scanner (System.in);
    static DecimalFormat twodec = new DecimalFormat("0.00");
    public static void main (String[]args)
    {
        Scanner input = new Scanner (System.in);
        computeTicketSales();
        
    }//end of main
    
    public static void computeTicketSales()
    {   
        char loopAnswer=0;
        do {
        displayProjectDetails();
        int eventType = getEventType();
        String eventName = getEventName(eventType);
        double basePrice = getBasePrice(eventType);
        int seatingCategory = getSeatingCategory();
        String seatingCategoryName = getSeatingCategoryName (seatingCategory);
        double seatingPrice = computeSeatingPrice(basePrice, seatingCategory);
        int amount = getAmount();
        double totalTicketPrice = computeTotalTicketPrice (seatingPrice,amount);
        double discountRate = getDiscountRate(amount);
        double totalAmount = computeTotalAmount(totalTicketPrice, discountRate);
        String discountPercentageName = getDiscountPercentageName (amount);
        displaySummary(eventName, seatingCategoryName, amount, totalTicketPrice, discountPercentageName, totalAmount);
        do{
        System.out.println("[Y/N] Would you like to make another purchase?");
        loopAnswer=input.next().charAt(0);
        loopAnswer=Character.toUpperCase(loopAnswer);
        if (loopAnswer=='N')
        {
        System.exit(0);
        }
        else 
        {
        System.out.println("Invalid input, please try again.");
        }
        } while (loopAnswer!='N'&&loopAnswer!='Y');
        }   while (loopAnswer=='Y');
    }
    
    
     public static void displayProjectDetails(){
         
         System.out.println("Project 8 : Ticket Sales Computation");
         System.out.println("Almalel, Kirstjn Euskei Austria A. \nOcampo, Euan Emmanuel S. \nSantos, Ryan Gabriel A.\nBSIT 1D-G1");
         
         
     }
     public static int getEventType()
     {
        int eventType;
        char ans = 0;
        do{
        System.out.println("Good Day! Please select your preferred Event Type.");
        System.out.println("---------------------------------------------------");
        System.out.println("Event Type                    Base Price per Ticket");
        System.out.println("[1] Concert                   P 1,500.00");
        System.out.println("[2] Sport Event               P 1,200.00");
        System.out.println("[3] Theater Play              P 1,000.00");
        System.out.println("[4] Movie Screening           P 350.00");
        System.out.println("---------------------------------------------------");
        System.out.print("Event Type       : ");
        eventType = input.nextInt();
        if (eventType >=1 && eventType <=4) {
            return eventType;
        } else {
            System.out.println("Invalid Choice of Event Type.");
        do{
            System.out.println("[Y/N] Select Event Type Again?");
            ans=input.next().charAt(0);
            ans=Character.toUpperCase(ans);
        if (ans=='N'){
            System.exit(0);
        }
        else 
        {
        System.out.println("Invalid input, please try again.");
        }
        } while (ans!='N'&&ans!='Y');
        }
        } while(ans=='Y');
        return eventType;
     }   
    public static String getEventName (int eventType)
    {  String eventName;
       eventName=null;
       if (eventType == 1) {
            eventName=("[1] Concert");
        } else if (eventType == 2) {
            eventName=("[2] Sport Event");
        } else if (eventType == 3) {
            eventName=("[3] Theater Play");
        } else {
            eventName=("[4] Movie Screening");
        }
       return eventName;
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
        } else {
            basePrice = 350.00;
        }

        return basePrice;
     } 
        
     public static int getSeatingCategory()
     {
        int seatingCategory;
        char ans=0;
        do{
        System.out.println("\nPlease select your preferred Seating Category.");
        System.out.println("---------------------------------------------------");
        System.out.println("Seating Category              Add-on Fee per Ticket");
        System.out.println("[1] Front Rows/Premium Seats  P 800.00");
        System.out.println("[2] Regular Seating           P 300.00");
        System.out.println("[3] General Admission         No Add-on Fee");
        System.out.println("---------------------------------------------------");
        System.out.print("Seating Category : ");
        seatingCategory = input.nextInt();
        if (seatingCategory >=1 && seatingCategory <=3) {
            return seatingCategory;
        }
        else{
            System.out.println("Invalid Choice of Seating Category.");
        do{
            System.out.println("[Y/N] Select Seating Category Again?");
            ans=input.next().charAt(0);
            ans=Character.toUpperCase(ans);
        if (ans=='N'){
            System.exit(0);
        } else{
            System.out.println("Invalid input. Please enter a valid one.");
        }
        }while(ans!='N'&&ans!='Y');
        }
        }while(ans=='Y');
        return seatingCategory;
     }
     public static String getSeatingCategoryName (int seatingCategory)
    {  String seatingCategoryName;
       seatingCategoryName=null;
       if (seatingCategory == 1) {
            seatingCategoryName=("[1] Front Rows/Premium Seats");
        } else if (seatingCategory == 2) {
            seatingCategoryName=("[2] Regular Seating");
        } else 
            seatingCategoryName=("[3] General Admission");
     return seatingCategoryName;
    }
     
     public static double computeSeatingPrice(double basePrice, int seatingCategory) 
    {

        double seatingPrice = 0; 

        if (seatingCategory == 1) {
            seatingPrice = basePrice + 800.00;
        } else if (seatingCategory == 2) {
            seatingPrice = basePrice + 300.00;
        } else{
            seatingPrice = basePrice;
        }

        return seatingPrice;  
    }
    
     public static int getAmount()
    {
    
    int amount = 0;    
    char ans = 0;
    
    do{
    System.out.println("\nPlease input the Amount of Ticket you will avail.");
    System.out.println("---------------------------------------------------");
    System.out.println("No, of Tickets                Discount Rate");
    System.out.println("1-2  Tickets                  No  Discount");
    System.out.println("3-5  Tickets                  5%  Discount");
    System.out.println("6-10 Tickets                  10% Discount");
    System.out.println("More than 10 Tickets          15% Discount");
    System.out.println("---------------------------------------------------");
    System.out.print("Amount of Tickets    : ");     
    amount=input.nextInt();
    if (amount>0){
       return amount;
    } else if (amount<0){
        System.out.println("Invalid amount of tickets.");
    do {
        System.out.println("[Y/N] Input Ticket Amount Again?");
            ans=input.next().charAt(0);
            ans=Character.toUpperCase(ans);
            if (ans=='N')
            {System.exit(0);}
            else {
            System.out.println("Invalid input. Please try again.");
            }
    }while(ans!='N'&& ans!='Y');
    }else if (amount==0){
        System.out.println("No amount of tickets has been inputted.");
    do{
        System.out.println("[Y/N] Input Ticket Amount Again?");
            ans=input.next().charAt(0);
            ans=Character.toUpperCase(ans);
            if (ans=='N')
            {System.exit(0);}
            else {
            System.out.println("Invalid input. Please try again.");
            }
    }while(ans!='N'&&ans!='Y'); 
    } 
    }while (ans=='Y');
    return amount;
    }
     public static double computeTotalTicketPrice(double seatingPrice, int amount) 
    {
    double totalTicketPrice=0;
    totalTicketPrice = amount * seatingPrice;
    
    return totalTicketPrice;
    
    }
     public static double getDiscountRate (int amount){
         
         double discountRate = 0;
    if (amount>=1&&amount<=2) {
        discountRate = 0;
    } else if (amount >= 3&& amount <= 5  ) {
        discountRate = 0.05;
    } else if (amount >= 6&& amount <= 10) {
        discountRate = 0.10;
    } else {
        discountRate = 0.15;
    }
    
    return discountRate;
     }
     
     public static double computeTotalAmount(double totalTicketPrice, double discountRate) 
    {
    double totalAmount = 0;
    double discountAmount = 0;
    discountAmount = totalTicketPrice * discountRate;
    totalAmount = totalTicketPrice - discountAmount;
    
    return totalAmount; 
    
    }
     
    public static String getDiscountPercentageName (int amount)
    {  String discountPercentageName;
       discountPercentageName=null;
       if (amount>=1&&amount<=2) {
           discountPercentageName=("No discount");
        } else if (amount >= 3&& amount <= 5  ) {
           discountPercentageName=("5%");
        } else if (amount >= 6&& amount <= 10) {
           discountPercentageName=("10%");
        } else {
           discountPercentageName=("15%");
        } 
     return discountPercentageName;
    }
     
    public static void displaySummary(String eventName, String seatingCategoryName,double amount, double totalTicketPrice, String discountPercentageName, double totalAmount) 
    {
    System.out.println("\n=============== TICKET SALE SUMMARY ===============");
    System.out.println("Event Type               : " + eventName);
    System.out.println("Seating Category         : " + seatingCategoryName);
    System.out.println("No. of Ticket/s          : " + twodec.format(amount) );
    System.out.println("Total Ticket Price       : P " + twodec.format(totalTicketPrice));
    System.out.println("Amount of Discount Rate  : " + discountPercentageName);
    System.out.println("Total Amount w/ Discount : P " + twodec.format(totalAmount));
    System.out.println("=========== THANK YOU FOR YOUR PURCHASE! ===========");
    }
     
     
     
}
