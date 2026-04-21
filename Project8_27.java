
package activities;

import java.util.Scanner;
        
public class Project8_27 {
    
    public static void main (String[]args){
        
        Scanner input = new Scanner (System.in);
        int eventType, seatingCategory;
        double price=0,amount=0;//category=0;discountamount=0;
        
        System.out.println("Event Type");
        System.out.println("[1] Concert");
        System.out.println("[2] Sport Event");
        System.out.println("[3] Theater Play");
        System.out.println("[4] Movie Screening");
        System.out.println("-----------------------------");
        System.out.print("Event Type  :    ");
        eventType = input.nextInt();
            
        if (eventType == 1){
            price=3500.00;
            System.out.println("Seating Category");
            System.out.println("[1] Front Rows/Premium Seats");
            System.out.println("[2] Regular Seating");
            System.out.println("[3] General Admission");
            System.out.println("-----------------------------");
            System.out.print("Seating Category  :    ");
            seatingCategory = input.nextInt();
            
                if(seatingCategory == 1){
                    price = price + 800.00;
                    }else if (seatingCategory == 2){
                      price = price + 300.00 ;
                      }else if (seatingCategory == 3){
                      price = price;
                      }else System.out.println("Invalid Seating Category");
                          
                      System.out.println("Amount of Tickets  :    ");
                      amount = input.nextDouble();
                      double pricetotal = 0,discountamount=0;
                      
                      if (amount<=2){
                        double discountpercentage = 0;
                        pricetotal = amount * price;
                        discountamount = pricetotal * discountpercentage;
                                
                            }else if (amount<2 || amount <=5){
                            double discountpercentage = 0.05;
                            pricetotal=amount*price;
                            discountamount=pricetotal*discountpercentage;
                                    }else if (amount>5 || amount<=10){
                                    pricetotal=amount*price;
                                    double discountpercentage = 0.10;
                                    discountamount=pricetotal*discountpercentage;
                                            }else if (amount >5){
                                            pricetotal=amount*price;
                                            double discountpercentage = 0.15;
                                            discountamount=pricetotal*discountpercentage;   
                                            }else 
                                            System.out.println("Invalid Amount");
                      
                      pricetotal=pricetotal-discountamount;
             
                      
            System.out.println("Event Type  :    " + eventType);
            System.out.println("Seating Category  :    " + seatingCategory);
            System.out.println("Amount of Tickets  :    " + amount);
            System.out.println("Price Total  :    " + pricetotal);
            
            }else if(eventType == 2){
                price = 1200.00;
                
            System.out.println("Seating Category");
            System.out.println("[1] Front Rows/Premium Seats");
            System.out.println("[2] Regular Seating");
            System.out.println("[3] General Admission");
            System.out.println("-----------------------------");
            System.out.print("Seating Category  :    ");
            seatingCategory = input.nextInt();
            
                if(seatingCategory == 1){
                    price = price + 800.00;
                    }else if (seatingCategory == 2){
                     }else if (seatingCategory == 3){
                      price = price;
                      }else System.out.println("Invalid Seating Category");
                
                System.out.print("Amount of Tickets  :    ");
                      amount = input.nextDouble();
                      double pricetotal = 0,discountamount=0;
                      
                      if (amount<=2){
                        double discountpercentage = 0;
                        pricetotal = amount * price;
                        discountamount = pricetotal * discountpercentage;
                                
                            }else if (amount<2 || amount <=5){
                            double discountpercentage = 0.05;
                            pricetotal=amount*price;
                            discountamount=pricetotal*discountpercentage;
                                    }else if (amount>5 || amount<=10){
                                    pricetotal=amount*price;
                                    double discountpercentage = 0.10;
                                    discountamount=pricetotal*discountpercentage;
                                            }else if (amount >5){
                                            pricetotal=amount*price;
                                            double discountpercentage = 0.15;
                                            discountamount=pricetotal*discountpercentage;   
                                            }else 
                                            System.out.println("Invalid Amount");
                      
                      pricetotal=pricetotal-discountamount;
                      
            System.out.println("Event Type  :    " + eventType);
            System.out.println("Seating Category  :    " + seatingCategory);
            System.out.println("Amount of Tickets  :    " + amount);
            System.out.println("Price Total  :    " + pricetotal);     
            
                }else if(eventType == 3){
                    price = 1000.00;
                    
                System.out.println("Seating Category");
                System.out.println("[1] Front Rows/Premium Seats");
                System.out.println("[2] Regular Seating");
                System.out.println("[3] General Admission");
                System.out.println("-----------------------------");
                System.out.print("Seating Category  :    ");
                seatingCategory = input.nextInt();
                
                if(seatingCategory == 1){
                price = price + 800.00;
                }else if (seatingCategory == 2){
                   }else if (seatingCategory == 3){
                      price = price;
                      }else System.out.println("Invalid Seating Category");
                    
                
                System.out.print("Amount of Tickets  :    ");
                      amount = input.nextDouble();
                      double pricetotal = 0,discountamount=0;
                      
                      if (amount<=2){
                        double discountpercentage = 0;
                        pricetotal = amount * price;
                        discountamount = pricetotal * discountpercentage;
                                
                            }else if (amount<2 || amount <=5){
                            double discountpercentage = 0.05;
                            pricetotal=amount*price;
                            discountamount=pricetotal*discountpercentage;
                                    }else if (amount>5 || amount<=10){
                                    pricetotal=amount*price;
                                    double discountpercentage = 0.10;
                                    discountamount=pricetotal*discountpercentage;
                                            }else if (amount >5){
                                            pricetotal=amount*price;
                                            double discountpercentage = 0.15;
                                            discountamount=pricetotal*discountpercentage;   
                                            }else 
                                            System.out.println("Invalid Amount");
                      
                      pricetotal=pricetotal-discountamount;
            System.out.println("Event Type  :    " + eventType);
            System.out.println("Seating Category  :    " + seatingCategory);
            System.out.println("Amount of Tickets  :    " + amount);
            System.out.println("Price Total  :    " + pricetotal);    
            
                    }else if(eventType == 4){
                    price = 350.00;
                    
                    System.out.println("Seating Category");
                    System.out.println("[1] Front Rows/Premium Seats");
                    System.out.println("[2] Regular Seating");
                    System.out.println("[3] General Admission");
                    System.out.println("-----------------------------");
                    System.out.print("Seating Category  :    ");
                    seatingCategory = input.nextInt();
                    
                    if(seatingCategory == 1){
                    price = price + 800.00;
                        }else if (seatingCategory == 2){
                         }else if (seatingCategory == 3){
                      price = price;
                      }else System.out.println("Invalid Seating Category");
                    
                    System.out.print("Amount of Tickets  :    ");
                      amount = input.nextDouble();
                      double pricetotal = 0,discountamount=0;
                      
                      if (amount<=2){
                        double discountpercentage = 0;
                        pricetotal = amount * price;
                        discountamount = pricetotal * discountpercentage;
                                
                            }else if (amount<2 || amount <=5){
                            double discountpercentage = 0.05;
                            pricetotal=amount*price;
                            discountamount=pricetotal*discountpercentage;
                                    }else if (amount>5 || amount<=10){
                                    pricetotal=amount*price;
                                    double discountpercentage = 0.10;
                                    discountamount=pricetotal*discountpercentage;
                                            }else if (amount >5){
                                            pricetotal=amount*price;
                                            double discountpercentage = 0.15;
                                            discountamount=pricetotal*discountpercentage;   
                                            }else 
                                            System.out.println("Invalid Amount");
                      
                      pricetotal=pricetotal-discountamount;
                      
            System.out.println("Event Type  :    " + eventType);
            System.out.println("Seating Category  :    " + seatingCategory);
            System.out.println("Amount of Tickets  :    " + amount);
            System.out.println("Price Total  :    " + pricetotal);              
                        }else
                        System.out.println("Invalid Event Type");
            
           
            
        
        
        
        
        
    }
    
}
