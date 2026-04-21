
package activities;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Activity5_27 
{
    public static void main (String[] args)
    
    {
    Scanner input = new Scanner(System.in);
    DecimalFormat twodec = new DecimalFormat("0.00");
    int ch;
    double radius,length,width, base, height, circle,rectangle,triangle;
    
     System.out.println("Area Computation");
     System.out.println("Select the shape to compute its area:");
     System.out.println("[1] Circle");
     System.out.println("[2] Rectangle");
     System.out.println("[3] Triangle");
     System.out.println("-----------------------------------");
     
     System.out.print("Enter your choice  :    ");
     ch = input.nextInt();
     System.out.println(" ");
     
     if(ch==1)
        {
         System.out.println("Area of Circle");
         System.out.print("Radius  :   ");
         radius= input.nextDouble();
         circle=3.14*radius*radius;
         System.out.println("Area    :   " + twodec.format(circle));
     
        }
        else if(ch==2)
             {
              System.out.println("Area of Rectangle");
              System.out.print("Length  :   ");
              length = input.nextDouble();
              System.out.print("Width   :   ");
              width = input.nextDouble();
              rectangle = length*width;
              System.out.println("Area    :   " + twodec.format(rectangle));
        
              }
                else if (ch==3)
                    {
                    System.out.println("Area of Triangle");                 
                    System.out.print("Base    :   ");
                    base = input.nextDouble();
                    System.out.print("Height  :   ");
                    height = input.nextDouble();
                    triangle = 0.5*base*height;
                    System.out.println("Area    :   " + twodec.format(triangle));      
                    }
                        else
                            {
                        
                            System.out.println("You have entered an invalid choice");
                            }
                            
    }
}
