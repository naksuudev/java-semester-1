
import java.util.*;

public class hot22 {

    // getKitCode
    public static char CodeKit(Scanner input)
    {
        char kitcode;

        System.out.print("Enter kit code: ");
        kitcode = input.next().charAt(0);

        return kitcode;
    }

    // calculateSubtotalFee
    public static double SubTotal(double totalslot, double price)
    {
        double subtotal;

        subtotal = totalslot * price;

        return subtotal;
    }

    // calculateGroupDiscount
    public static double GroupDiscount(double subtotal, double rate)
    {
        double discount;

        discount = subtotal * rate;

        return discount;
    }

    // calculateTotalFee
    public static double TotalFee(double subtotal, double discount, double tax)
    {
        double totalfee;

        totalfee = ((subtotal - discount) + 15) * (1 + tax);

        return totalfee;
    }

    // Display
    public static void Display(String productionlead, int rentalrefer,
            int fullslot, int halfslot, char kitcode,
            double subtotal, double discount, double totalfee)
    {
        System.out.println("\n--- Summary ---");
        System.out.println("Production Lead: " + productionlead);
        System.out.println("Rental reference: " + rentalrefer);
        System.out.println("Full-day slots: " + fullslot);
        System.out.println("Half-day slots: " + halfslot);
        System.out.println("Kit code: " + kitcode);
        System.out.printf("Subtotal: RM %.2f%n", subtotal);
        System.out.printf("Group discount: RM %.2f%n", discount);
        System.out.printf("Total fee: RM %.2f%n", totalfee);
    }

    // Main
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        String productionlead;
        int rentalrefer, fullslot, halfslot;

        char kitcode;

        double totalslot, subtotal, discount, totalfee;
        double price = 0, rate, tax = 0.06;

        System.out.println("===== Mobile Equipment Rental =====");

        System.out.print("Enter production lead: ");
        productionlead = input.nextLine();

        System.out.print("Enter rental reference: ");
        rentalrefer = input.nextInt();

        System.out.print("Enter full-day slots: ");
        fullslot = input.nextInt();

        System.out.print("Enter half-day slots: ");
        halfslot = input.nextInt();

        System.out.println("\n--- List Of Kit ---");
        System.out.println("Tripod Kit - A - RM 40.00");
        System.out.println("Audio Kit - B - RM 60.00");
        System.out.println("Lighting Kit - C - RM 80.00");
        System.out.println("Streaming Kit - D - RM 100.00");
        System.out.println("Camera Kit - E - RM 120.00");
        System.out.println("Studio Kit - F - RM 160.00");

        // Get kit code
        kitcode = CodeKit(input);

        // Determine kit price
        if (kitcode == 'A' || kitcode == 'a')
        {
            price = 40;
        }
        else if (kitcode == 'B' || kitcode == 'b')
        {
            price = 60;
        }
        else if (kitcode == 'C' || kitcode == 'c')
        {
            price = 80;
        }
        else if (kitcode == 'D' || kitcode == 'd')
        {
            price = 100;
        }
        else if (kitcode == 'E' || kitcode == 'e')
        {
            price = 120;
        }
        else if (kitcode == 'F' || kitcode == 'f')
        {
            price = 160;
        }
        else
        {
            System.out.println("Invalid kit code!");
            input.close();
            return;
        }

        // Calculate total slots
        totalslot = fullslot + (halfslot / 2.0);

        // Determine group discount
        if (totalslot >= 1 && totalslot <= 3)
        {
            rate = 0.0;
        }
        else if (totalslot >= 4 && totalslot <= 8)
        {
            rate = 0.05;
        }
        else
        {
            rate = 0.10;
        }

        // Calculation
        subtotal = SubTotal(totalslot, price);

        discount = GroupDiscount(subtotal, rate);

        totalfee = TotalFee(subtotal, discount, tax);

        // Display
        Display(productionlead, rentalrefer, fullslot, halfslot,
                kitcode, subtotal, discount, totalfee);

        input.close();
    }
}
