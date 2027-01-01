import java.util.Scanner;

public class Booking {
    // Global (static) variables shared across methods
    static Scanner input = new Scanner(System.in);
    static String name;
    static String icPassport;
    static String pkg;
    static int numAdults;
    static int numChildren;
    static String travelDate;

    public static void getBookingInput() {
        System.out.print("Please enter your name: ");
        name = input.nextLine();

        System.out.print("Please enter your ic/passportnum: ");
        icPassport = input.nextLine();

        System.out.println("Enter the Package: A (Pulau Pangkor), B (Pulau Redang), C (Pulau Tioman), D (Tokyo), E (Seoul), F (England)");
        System.out.print("Please enter your package: ");
        pkg = input.nextLine().trim().toUpperCase();

        System.out.print("Please enter the number of adults: ");
        numAdults = input.nextInt();

        System.out.print("Please enter the number of children: ");
        numChildren = input.nextInt();
        input.nextLine(); // Clear newline buffer

        System.out.print("Please enter the travel date (dd/mm/yy): ");
        travelDate = input.nextLine().trim();
    }

    public static double calculateFee(String pkg, int numAdults, int numChildren, String travelDate) {
        // Extract month using split("/")
        String[] dateParts = travelDate.split("/");
        int month = Integer.parseInt(dateParts[1]);

        double packagePrice = 0.0;
        double monthExtraPerAdult = 0.0;
        double childFeePerPax = 0.0;
        boolean isDomestic = false;

        // Determine package price & destination type using if-else if
        if (pkg.equals("A")) {
            packagePrice = 500.0;
            isDomestic = true;
        } else if (pkg.equals("B")) {
            packagePrice = 400.0;
            isDomestic = true;
        } else if (pkg.equals("C")) {
            packagePrice = 600.0;
            isDomestic = true;
        } else if (pkg.equals("D")) {
            packagePrice = 5000.0;
            isDomestic = false;
        } else if (pkg.equals("E")) {
            packagePrice = 4500.0;
            isDomestic = false;
        } else if (pkg.equals("F")) {
            packagePrice = 7000.0;
            isDomestic = false;
        } else {
            System.out.println("Invalid package selected.");
        }

        // Determine month extra charge (per adult) and child fee (per child)
        if (packagePrice > 0) {
            if (isDomestic) {
                childFeePerPax = 300.0;
                if (month == 6) {
                    monthExtraPerAdult = 100.0;
                } else if (month == 11) {
                    monthExtraPerAdult = 150.0;
                } else if (month == 12) {
                    monthExtraPerAdult = 200.0;
                }
            } else {
                childFeePerPax = 2000.0;
                if (month == 6) {
                    monthExtraPerAdult = 200.0;
                } else if (month == 11) {
                    monthExtraPerAdult = 220.0;
                } else if (month == 12) {
                    monthExtraPerAdult = 300.0;
                }
            }
        }

        double vacationPackageTotal = packagePrice * numAdults;
        double additionalFee = (monthExtraPerAdult * numAdults) + (childFeePerPax * numChildren);

        return vacationPackageTotal + additionalFee;
    }

    public static double calculateTotalBookingOrder(double packageAndAdditional) {
        double tax = packageAndAdditional * 0.1;
        double serviceCharge = 10.0;
        return packageAndAdditional + tax + serviceCharge;
    }

    public static void main(String[] args) {
        System.out.println("====Welcome to Atlantis Travel Agency Booking System====");
        System.out.print("Please enter the number of bookings: ");
        int numBookings = input.nextInt();
        input.nextLine(); // Clear newline buffer

        double grandTotal = 0.0;

        for (int i = 1; i <= numBookings; i++) {
            System.out.println("\nBooking #" + i);
            getBookingInput();

            double packageAndAdditional = calculateFee(pkg, numAdults, numChildren, travelDate);
            double totalBookingOrder = calculateTotalBookingOrder(packageAndAdditional);

            grandTotal += totalBookingOrder;

            // Display output
            System.out.println("\nBooking Summary:");
            System.out.println("Name: " + name);
            System.out.println("IC/Passport: " + icPassport);
            System.out.println("Package: " + pkg);
            System.out.println("Number of Adults: " + numAdults);
            System.out.println("Number of Children: " + numChildren);
            System.out.println("Travel Date: " + travelDate);
            System.out.printf("Vacation Package and additional fees: %.2f%n", packageAndAdditional);
            System.out.printf("Total for Booking #%d (with tax and booking service charge): RM%.2f%n", i, totalBookingOrder);
        }

        System.out.printf("%nGrand Total: RM%.2f%n", grandTotal);
        input.close();
    }
}