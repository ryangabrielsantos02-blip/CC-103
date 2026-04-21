
package activities;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Activity6_27 
{
    public static void main( String[] args)
    {
     Scanner input = new Scanner(System.in);
     DecimalFormat twodec = new DecimalFormat("0.00");
     char ch;
     double radius, length,width, base, height, circle,rectangle,triangle;
    
     System.out.println("Area Computation");
     System.out.println("Area of Computation");
     System.out.println("[C] Circle");
     System.out.println("[R] Rectangle");
     System.out.println("[T] Triangle");
     System.out.println("-----------------------------");
     
     System.out.print("Enter your choice:  ");
     ch = input.next().charAt(0);
     ch = Character.toUpperCase(ch);
     System.out.println(" ");
        
        switch(ch){
            
            case 'C': {
                System.out.println("Area of Circle");
                System.out.print("Radius  :   ");
                radius= input.nextDouble();
                circle=3.14*radius*radius;
                System.out.println("Area    :   " + twodec.format(circle));
                break;
            }
            
            case 'R': {
                System.out.println("Area of Rectangle");
                System.out.print("Length  :   ");
                length = input.nextDouble();
                System.out.print("Width   :   ");
                width = input.nextDouble();
                rectangle = length*width;
                System.out.println("Area    :   " + twodec.format(rectangle));
                break;
            }
         
            case 'T': {
                System.out.println("Area of Triangle");                 
                System.out.print("Base    :   ");
                base = input.nextDouble();
                System.out.print("Height  :   ");
                height = input.nextDouble();
                triangle = 0.5*base*height;
                System.out.println("Area    :   " + twodec.format(triangle));   
                break;
            }
            
            default: {
                System.out.println("You have entered an invalid choice");
                break;
            }   
        }
        System.out.println("-----------------------------");
    }
}
