import java.util.Scanner;

public class fee {

    public static char getCourseCode(Scanner input) {
        char code;
        do {
            System.out.print("Enter workshop course code (A-F): ");
            code = Character.toUpperCase(input.next().charAt(0));

            if (code < 'A' || code > 'F') {
                System.out.println("Invalid code. Please enter A-F.");
            }
        } while (code < 'A' || code > 'F');
        return code;
    }

    public static double calculateSubtotalFee(int numAdults, double price, int numJuniors) {
        double totalAdultFee, totalJuniorFee, subtotal;

        totalAdultFee = numAdults * price;
        totalJuniorFee = numJuniors * price * 0.70;  // 30% discount
        subtotal = totalAdultFee + totalJuniorFee;
        return subtotal;
    }

    public static double calculateTotalFee(double subtotal) {
        double tax, processingFee, total;

        tax = subtotal * 0.10;
        processingFee = 15;
        total = subtotal + tax + processingFee;
        return total;
    }
    
    public static void main(String[] args) {

        // ===== Declarations =====
        Scanner input = new Scanner(System.in);

        String name, ic;
        int numAdults, numJuniors;
        char code;

        double price;
        double subtotal;
        double tax, processingFee, total;

        // ===== Input =====
        System.out.println("===== AITech Academy Registration =====");

        System.out.print("Enter registrant name: ");
        name = input.nextLine();

        System.out.print("Enter IC/Passport number: ");
        ic = input.nextLine();

        System.out.print("Enter number of adult participants: ");
        numAdults = input.nextInt();

        System.out.print("Enter number of junior participants (below 16): ");
        numJuniors = input.nextInt();

        code = getCourseCode(input);

        // ===== Price based on workshop code =====
        if (code == 'A') {
            price = 600.00;
        } else if (code == 'B') {
            price = 700.00;
        } else if (code == 'C') {
            price = 800.00;
        } else if (code == 'D') {
            price = 5600.00;
        } else if (code == 'E') {
            price = 6000.00;
        } else {
            price = 6200.00; // code F
        }

        // ===== Subtotal =====
        subtotal = calculateSubtotalFee(numAdults, price, numJuniors);

        // ===== Total fee =====
       total = calculateTotalFee(subtotal);

        // ===== Output =====
        System.out.println("\n--- Booking Summary ---");
        System.out.println("Registrant Name: " + name);
        System.out.println("IC/Passport: " + ic);
        System.out.println("Workshop Code: " + code);
        System.out.println("Adults: " + numAdults + ", Juniors: " + numJuniors);

        System.out.println("\n--- Fee Details ---");
        System.out.printf("Subtotal (after junior discount): RM %.2f%n", subtotal);
        System.out.printf("Total Fee (with tax & processing): RM %.2f%n", total);

        input.close();
    }
}


// System.out.printf("Tax (10%%): RM %.2f%n", tax);
//  System.out.printf("Processing fee: RM %.2f%n", processingFee);