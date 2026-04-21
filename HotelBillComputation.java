package projects;

/**
 *
 * @author Gabon, Lucillo, Santos S.
 */
import java.util.Scanner;
import java.text.DecimalFormat;

public class HotelBillComputation
{

    public static Scanner s = new Scanner(System.in);
    public static DecimalFormat twodec = new DecimalFormat("0.00");

    public static double baseAmount = 0,
    totalBill = 0,
    extraGuestCharge = 0,
    extraCharge = 0.10,
    vat = 0;

    public static int roomRate = 0,
    nightNo = 0,
    extraGuestNo = 0;

    public static void main(String[] args)
    {
        char continueChoice = 'Y';
       
        do {
            billComputation();
            continueChoice = menuContChoice();
        } while (continueChoice != 'N');
        
        if (continueChoice == 'N') {
            System.out.println("Thank you!");
        }
    }

    public static void displayRooms()
    {
        System.out.println("Clark Marriott Hotel | Room Appointment System");
        System.out.println("Clark Freeport, Angeles, Pampanga");
        line();
        System.out.println("Room Type\t\t\t Rate per Night");
        space();
        System.out.println("[1] Standard\t\t\t Php. 1,800.00");
        System.out.println("[2] Deluxe\t\t\t Php. 2,300.00");
        System.out.println("[3] Suite\t\t\t Php. 3,000.00");
        System.out.println("[4] Exit");
        line();
    }

    public static void standardRoom()
    {
        line();
        System.out.println("\t\tRoom Description");
        space();
        System.out.println("Room Type:\t\t\t Standard");
        System.out.println("Rate per Night:\t\t\t Php. 1,800.00");
        System.out.println("Max Occupancy:\t\t\t 2");
        System.out.println("Extra Guest Allowed:\t\t None");
        line();
    }

    public static void deluxeRoom()
    {
        line();
        System.out.println("\t\tRoom Description");
        space();
        System.out.println("Room Type:\t\t\t Deluxe");
        System.out.println("Rate per Night:\t\t\t Php. 2,300.00");
        System.out.println("Max Occupancy:\t\t\t 2");
        System.out.println("Extra Guest Allowed:\t\t 1");
        System.out.println("Extra Charge per Person/Night:\t 10% of room rate");
        line();
    }

    public static void suiteRoom()
    {
        line();
        System.out.println("\t\tRoom Description");
        space();
        System.out.println("Room Type:\t\t\t Suite");
        System.out.println("Rate per Night:\t\t\t Php. 3,000.00");
        System.out.println("Max Occupancy:\t\t\t 4");
        System.out.println("Extra Guest Allowed:\t\t 2");
        System.out.println("Extra Charge per Person/Night:\t 10% of room rate");
        line();
    }

    public static void billComputation()
    {
        int roomChoice = 0,
        guestNo = 0;
        
        char continueChoice = 'N';

        do
        {
            HotelBillComputation.displayRooms(); // Display available rooms
            System.out.print("Choose room: ");
            roomChoice = s.nextInt();
            switch (roomChoice)
            {
                case 1:
                {
                    roomRate = 1800;

                    standardRoom(); // Display standard room details
                    continueChoice = continueChoice(); // Display Y/N options for the user

                    if (continueChoice == 'Y')
                    {
                            nightNo = nightNo(); // Calculate for the amount of night spent
                            line();
                            continueChoice = continueChoice();
                    }
                    break;
                }
                case 2:
                {
                    roomRate = 2300;
                    deluxeRoom(); // Display deluxe room details
                    continueChoice = continueChoice(); // Display Y/N options for the user

                    if (continueChoice == 'Y')
                    {
                        nightNo = nightNo(); // Calculate for the amount of night spent
                        line();
                        do
                        {
                            guestNo = guestNo(); // Calculate for the number of guest 

                            if (guestNo > 0 && guestNo <= 2) // If the number of guest is one or two
                            {
                                extraGuestNo = 0;
                            } else if (guestNo == 3) // If the number of guest is two, but there is an extra one guest
                            {
                                extraGuestNo = 1;
                            } else if (guestNo <= 0)
                            {
                                error1();
                            } else
                            {
                                error2();
                            }
                        } while (guestNo <= 0 || guestNo > 3);
                        line();
                        continueChoice = continueChoice();
                    }
                    
                    break;
                }
                case 3:
                {
                    roomRate = 3000;
                    suiteRoom(); // Display suite room details
                    continueChoice = continueChoice(); // Display Y/N options for the user
                    if (continueChoice == 'Y')
                    {
                        nightNo = nightNo();  // Calculate for the amount of night spent
                        line();
                        do
                        {
                            guestNo = guestNo(); // Calculate for the number of guest 
                            if (guestNo <= 4 && guestNo > 0) // If the number of guest is one, two, three, or four
                            {
                                extraGuestNo = 0;
                            } else if (guestNo == 5) // If the number of guest is four, but there is an extra guest
                            {
                                extraGuestNo = 1;
                            } else if (guestNo == 6) // If the number of guest is four, but there are two extra guests
                            {
                                extraGuestNo = 2;
                            } else if (guestNo <= 0)
                            {
                                error1();
                            } else
                            {
                                error2();
                            }
                        } while (guestNo <= 0 || guestNo > 6);
                        line();
                        continueChoice = continueChoice();
                    }
                    break;
                }

                case 4:
                {
                    line();
                    System.out.println("Do you want to quit the program?");
                    continueChoice = continueChoice();
                    switch (continueChoice)
                    {
                        case 'Y': 
                        {
                            System.out.println("Exiting the program.");
                            exit();
                            break;
                        }
                        case 'N':
                            continueChoice = 'N';
                            break;
                    }
                    break;
                }

                default:
                {
                    line();
                    space();
                    System.out.println("Error: Invalid choice.");
                    space();
                    line();
                }
            }
        } while (continueChoice == 'N');

        baseAmount = baseAmountComputation(roomRate, nightNo);
        extraGuestCharge = extraGuestComputation(extraGuestNo, extraCharge, roomRate, nightNo);
        vat = vatComputation(0.12, baseAmount, extraGuestCharge);
        
        totalBill = baseAmount + extraGuestCharge + vat;

        System.out.println("Clark Marriott Hotel | Room Appointment System");
        System.out.println("Clark Freeport, Angeles, Pampanga");
        line();
        System.out.println("Base Amount:\t\t\t Php. " + twodec.format(baseAmount));
        System.out.println("Extra Guest Charge:\t\t Php. " + twodec.format(extraGuestCharge));
        System.out.println("VAT:\t\t\t\t Php. " + twodec.format(vat));
        line();
        System.out.println("Total Bill:\t\t\t Php. " + twodec.format(totalBill));
        line();
    }

    public static void line()
    {
        System.out.println("------------------------------------------------");
    }

    public static void space()
    {
        System.out.println();
    }

    public static void exit()
    {
        System.exit(0);
    }

    public static void error1()
    {
        space();
        System.out.println("Error: Invalid number.");
        space();
    }

    public static void error2()
    {
        space();
        System.out.println("Error: The number of guests exceeds.");
        space();
    }

    // Non-void modules
    public static char continueChoice()
    {
        char choice;

        do
        {
            System.out.println("[Y] Continue");
            System.out.println("[N] Back to Main Menu");
            choice = s.next().charAt(0);
            choice = Character.toUpperCase(choice);
            line();
        } while (choice != 'Y' && choice != 'N');

        return choice;
    }

    public static char menuContChoice()
    {
        char choice;

        do
        {
            System.out.println("Do you want to make another room appointment?");
            System.out.println("[Y] Yes");
            System.out.println("[N] No");
            choice = s.next().charAt(0);
            choice = Character.toUpperCase(choice);
            line();
        } while (choice != 'Y' && choice != 'N');

        return choice;
    }

    public static double baseAmountComputation(double x, int y)
    {
        double amount = x * y;
        return amount;
    }

    public static int nightNo()
    {
        int night;

        do
        {
            System.out.print("How many nights: ");
            night = s.nextInt();
            if (night <= 0) {
                error1();
            }
        } while (night <= 0);

        return night;
    }

    public static int guestNo()
    {
        int guest;
        System.out.print("How many guests: ");
        guest = s.nextInt();
        return guest;
    }

    public static double extraGuestComputation(int extraGuestNo, double extraCharge, int roomRate, int nightNo)
    {
        double extraGuestComputation = (extraGuestNo) * (extraCharge * roomRate) * nightNo;
        return extraGuestComputation;
    }

    public static double vatComputation(double x, double y, double z)
    {
        double vat = x,
        baseAmount = y,
        extraGuestCharge = z;
        double vatComputation = vat * (baseAmount + extraGuestCharge);
        return vatComputation;
    }

}
