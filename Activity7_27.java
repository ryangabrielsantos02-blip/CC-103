package activities;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Activity7_27 
{
    public static void main (String[] args)
    {
    Scanner input = new Scanner(System.in);
    DecimalFormat twodec = new DecimalFormat("0.00");
    char code;
    int quan; 
    double prodA = 120.00,  prodB = 100.00;

    
    System.out.print("Product Code:  ");
    code = input.next().charAt(0);
    code = Character.toUpperCase(code);
    
   if (code == 'A')
   {
    System.out.print("Quantity:      ");
    quan = input.nextInt();
    System.out.println("-------------------------");
    if(quan>20)
            {
            System.out.println("Stock not sufficient");
            } else if (quan<=0)
                {
                System.out.println ("Invalid Quantity");
                }else 
                    {
                    System.out.println("Unit Price  :   " + twodec.format(prodA));
                    System.out.println("Amount Due  :   " + twodec.format(quan*prodA));
                    }
       
   }else if (code == 'B'){
     System.out.print("Quantity:      ");
     quan = input.nextInt();
     System.out.println("-------------------------");
     if(quan>30)
            {
            System.out.println("Stock not sufficient");
            } else if (quan<=0)
                {
                System.out.println ("Invalid Quantity");
                }else 
                    {
                    System.out.println("Unit Price  :   " + twodec.format(prodB));
                    System.out.println("Amount Due  :   " + twodec.format(quan*prodB));
                    }
    }else 
     {
     System.out.println("Product not available");}
    }
}
