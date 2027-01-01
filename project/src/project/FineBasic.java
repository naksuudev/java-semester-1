package project;
import java.util.*;           // for Scanner
import java.io.File;          // Import the File class
import java.io.FileNotFoundException; // file not found
import java.io.FileWriter;    // Import the FileWriter class
import java.io.IOException;   // Import to handle errors

public class FineBasic {

    // void, no parameter: show the offence menu
    public static void Menu() {
        System.out.println();
        System.out.println("================ TRAFFIC FINE SYSTEM ================");
        System.out.println("Offence            | Car (RM) | Moto (RM) | Lorry (RM)");
        System.out.println("------------------------------------------------------");
        System.out.println("1. Speeding        |  300.00  |  150.00   |  400.00");
        System.out.println("2. Red Light       |  250.00  |  150.00   |  350.00");
        System.out.println("3. Illegal Parking |  100.00  |   50.00   |  200.00");
        System.out.println("======================================================");
        System.out.println("EXTRA CHARGES & DISCOUNTS:");
        System.out.println("* Speeding      : +RM 5/kmh (+RM 200 if > 40km/h)");
        System.out.println("* Past Offences : 1-2 (+20%) | 3+ (+50%)");
        System.out.println("* Payment Time  : <=14 days (-20%) | >30 days (+10%)");
        System.out.println("======================================================");     
        }

    // non-void, no parameter: get offence code 1-3
    public static char offenceCode() {
        // Scanner to read keyboard input
        Scanner sc = new Scanner(System.in);
        // store the key typed by the user
        char code;
        // repeat at least once
        do {
            System.out.print("Choose offence (1-3): ");
            // read the first character typed
            code = sc.next().charAt(0);
            // check for a wrong code
            if (code < '1' || code > '3') {
                System.out.println("Invalid code. Please enter 1-3.");
            }
        } while (code < '1' || code > '3');
        // send the offence code back
        return code;
    }

    // non-void, no parameter: get vehicle type 1-3
    public static char vehicleType() {
        // Scanner to read keyboard input
        Scanner sc = new Scanner(System.in);
        // store the vehicle type typed
        char type;
        // repeat at least once
        do {
            System.out.print("Vehicle [Car:1 Motorcycle:2 Lorry:3]: ");
            // read the first character typed
            type = sc.next().charAt(0);
            // check for a wrong code
            if (type < '1' || type > '3') {
                System.out.println("Invalid code. Please enter 1-3.");
            }
        } while (type < '1' || type > '3');
        // send the vehicle type back
        return type;
    }

    // non-void, with parameters: add the speeding charge
    public static double speed(int offence, double amount) {
        // Scanner to read keyboard input
        Scanner sc = new Scanner(System.in);
        // decision: only speeding needs the speed
        if (offence == 1) {
            // -1 means no valid number yet
            int over = -1;
            // repeat at least once
            do {
                System.out.print("Speed over limit (km/h): ");
                if (sc.hasNextInt()) {      // is it a number?
                    over = sc.nextInt();
                } else {
                    sc.next();              // throw away the letters
                }
                if (over < 0) {
                    System.out.println("Invalid. Please enter a number.");
                }
            } while (over < 0);
            amount = amount + over * 5;     // RM5 per km/h
            // nested decision
            if (over > 40) {
                amount = amount + 200;
            }
        }
        // send the new amount back
        return amount;
    }

    // non-void, no parameter: get number of days
    public static int Days() {
        // Scanner to read keyboard input
        Scanner sc = new Scanner(System.in);
        // -1 means no valid number yet
        int days = -1;
        // repeat at least once
        do {
            System.out.print("Days since fine was given: ");
            if (sc.hasNextInt()) {      // is it a number?
                days = sc.nextInt();
            } else {
                sc.next();              // throw away the letters
            }
            if (days < 0) {
                System.out.println("Invalid. Please enter a number.");
            }
        } while (days < 0);
        // send the number of days back
        return days;
    }

    // non-void, no parameter: get number of past offences
    public static int previousOffence() {
        // Scanner to read keyboard input
        Scanner sc = new Scanner(System.in);
        // -1 means no valid number yet
        int previous = -1;
        // repeat at least once
        do {
            System.out.print("Past offences: ");
            if (sc.hasNextInt()) {      // is it a number?
                previous = sc.nextInt();
            } else {
                sc.next();              // throw away the letters
            }
            if (previous < 0) {
                System.out.println("Invalid. Please enter a number.");
            }
        } while (previous < 0);
        // send the past offences back
        return previous;
    }

    // non-void, with parameters: repeat charge and payment time
    public static double offenderCharge(int previous, double amount, int days) {
        // decision: repeat offender charge
        if (previous >= 3) {
            amount = amount * 1.5; // add 50%
        } else if (previous >= 1) {
            amount = amount * 1.2;          // add 20%
        }
        // payment time
        if (days <= 14) {
            amount = amount * 0.8;          // 20% discount
        } else if (days > 30) {
            amount = amount * 1.1;          // 10% late charge
        }
        // send the new amount back
        return amount;
    }

    // non-void, with parameters: print invoice and ask to continue
    public static char displayOutput(String plate, String[] name,
            int[] count, int index, double amount) {
        // store the y or n answer
        char again;
        // Scanner to read keyboard input
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.println("------- FINE INVOICE -------");
        System.out.println("Plate   : " + plate);
        System.out.println("Offence : " + name[index]);
        System.out.printf("Total   : RM %.2f%n", amount);
        System.out.println("----------------------------");
        // add one fine to this offence
        count[index] = count[index] + 1;
        System.out.print("Another fine? (y/n): ");
        // read the answer
        again = sc.next().charAt(0);
        System.out.println("");
        while (again != 'y' && again != 'Y'
                && again != 'n' && again != 'N') {
            System.out.println("Invalid code. Please enter y or n!!");
            System.out.println("");
            System.out.print("Another fine? (y/n): ");
            // read the answer
            again = sc.next().charAt(0);
        }
        // send the answer back
        return again;
    }

    // void, with parameters: print the final report
    public static void displayReport(String[] name, int[] count, double overallTotal) {
        System.out.println("===== REPORT =====");
        // loop through the 3 rows
        for (int i = 0; i < 3; i++) {
            System.out.println(name[i] + " : " + count[i]);
        }
        System.out.printf("Overall Total : RM %.2f%n", overallTotal);
    }

    // main function: program starts here
    public static void main(String[] args) {
        // try the code that uses files
        try {
            // Scanner to read keyboard input
            Scanner sc = new Scanner(System.in);
            // total of all fines
            double overallTotal = 0;
            // 2D array: basic fine [offence][vehicle]
            double[][] rate = new double[3][3];
            // ----- READ FILE -----
            File myObj = new File("fine_rates.txt");
            // open the file for reading
            Scanner myReader = new Scanner(myObj);
            int row = 0;
            while (row < 3 && myReader.hasNextLine()) {
                String data = myReader.nextLine();      // read one line
              //  System.out.println(data);               // show the data read
                Scanner line = new Scanner(data);       // read numbers in it
                for (int j = 0; j < 3; j++) {
                    rate[row][j] = line.nextDouble();
                }
                row++;
            }
            // close the file after reading
            myReader.close();
            // offence names, and 1D array to count the fines
            String[] name = {"Speeding", "Red Light", "Illegal Parking"};
            int[] count = new int[3];
            // ----- OPEN FILE TO WRITE (true = append) -----
            FileWriter myWriter = new FileWriter("fine_records.txt", true);
            // store the y or n answer
            char again;
            // repeat at least once
            do {
                // show the menu
                Menu();
                // offence code 1-3
                char code;
                code = offenceCode();
                int offence = code - '0';       // change '1' into number 1
                int index = offence - 1;        // array starts at 0
                System.out.print("Plate number (no space): ");
                
                // read the plate number
                String plate = sc.nextLine(); // read the whole line
                // skip the empty line left by earlier input
                while (plate.trim().isEmpty()) {
                    plate = sc.nextLine(); // read again
                }
                
                // vehicle type 1-3
                char type;
                type = vehicleType();
                
                // change the character into a number
                int vehicle = type - '0';
                
                // take the basic fine from the 2D array
                double amount = rate[index][vehicle - 1];
                
                // only speeding needs the speed
                amount = speed(offence, amount);
                
                // days since the fine was given
                int days;
                days = Days();
                int previous;
                previous = previousOffence();
                
                // repeat offender charge
                amount = offenderCharge(previous, amount, days);
                
                // add to the overall total
                overallTotal = overallTotal + amount;
                
                // ----- WRITE FILE -----
                myWriter.write(plate + "," + name[index] + "," + amount + "\n");
                
                // print the invoice
                again = displayOutput(plate, name, count, index, amount);
                
            } while (again == 'y' || again == 'Y');
            
            myWriter.close();   // close file to save data
            
            // report: number of fines for each offence
            displayReport(name, count, overallTotal);
        }
        
        // runs if there is a file problem
        catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
