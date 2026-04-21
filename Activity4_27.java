
package activities;

import java.util.Scanner;
import java.text.DecimalFormat;

public class Activity4_27
{
   public static void main(String[] args)
   {

    Scanner input = new Scanner(System.in);
    DecimalFormat twodec = new DecimalFormat("0.00");
    
    double quiz, activity, project, exam, standing, grade ;
    
    quiz = 0 ;activity = 0 ;project = 0 ;exam = 0 ;standing = 0 ; grade = 0 ;
    System.out.print("Quiz             :  ");
    quiz = input.nextDouble();
    System.out.print("Activity         :  ");
    activity = input.nextDouble();
    System.out.print("Project          :  ");
    project = input.nextDouble();
    System.out.print("Exam             :  ");
    exam = input.nextDouble();
    System.out.print("Class Standing   :  ");
    standing = input.nextDouble();
    
    grade = (quiz*0.20)+ (activity*0.15)+ (project*0.25)+(exam*0.30)+(standing*0.10);
    System.out.println("------------------------------------");
    System.out.println("Final Grade      :  " + twodec.format(grade));
    
    if(grade>=75)
    {
        System.out.println("Remarks          :  " + "PASSED");
    }else
    {
        System.out.println("Remarks          :  " + "FAILED");
    }
    }
   }
