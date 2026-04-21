
package activities;

import java.util.Scanner;

public class Activity8_27 
{
    public static void main(String[] args)
    {
        
    Scanner input = new Scanner(System.in);
    int  multiplier = 0, multiplicand = 0, product = 0;
        
    System.out.print("Multiplicand  :    ");
    multiplicand = input.nextInt();
    System.out.print("Multiplier  :    ");
    multiplier = input.nextInt();
 
    for(int x=0;x<multiplier;x++)
    {
    product = product +  multiplicand ; 
    }
    System.out.println("--------------------");
    if(multiplicand<0 || multiplier <0){
    System.out.println("Negative number/s not accepted");
    }else System.out.println("Product  :    " + product);
    
    }
}
