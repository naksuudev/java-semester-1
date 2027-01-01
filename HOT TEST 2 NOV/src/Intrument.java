import java.util.Scanner;

public class Intrument {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char continueChoice;

        System.out.println("====================================");
        System.out.println("SPACE EQUIPMENT REFURBISHMENT REPORT");
        System.out.println("====================================");

        do {
            String category, condition, conservationprio;
            double treatmentcost, rate;
            char categorycode, conditioncode;

            System.out.print("Enter Instrument ID: ");
            String id = input.nextLine();

            System.out.print("Enter Instrument Age: ");
            int age = input.nextInt();

            do {
                System.out.print("Enter Instrument Category (S/M/T/N): ");
                categorycode = Character.toUpperCase(input.next().charAt(0));

                if (categorycode != 'S' && categorycode != 'M'
                        && categorycode != 'T' && categorycode != 'N') {
                    System.out.println("Please enter S, M, T, or N.");
                }
            } while (categorycode != 'S' && categorycode != 'M'
                    && categorycode != 'T' && categorycode != 'N');

            if (categorycode == 'S') {
                category = "Optical Sensor";
                treatmentcost = 1800.00;
            } else if (categorycode == 'M') {
                category = "Communication Module";
                treatmentcost = 950.00;
            } else if (categorycode == 'T') {
                category = "Thermal Detector";
                treatmentcost = 700.00;
            } else {
                category = "Navigation Unit";
                treatmentcost = 1250.00;
            }

            do {
                System.out.print("Enter Instrument Condition (O/W/C/U): ");
                conditioncode = Character.toUpperCase(input.next().charAt(0));

                if (conditioncode != 'O' && conditioncode != 'W'
                        && conditioncode != 'C' && conditioncode != 'U') {
                    System.out.println("Please enter O, W, C, or U.");
                }
            } while (conditioncode != 'O' && conditioncode != 'W'
                    && conditioncode != 'C' && conditioncode != 'U');

            if (conditioncode == 'O') {
                condition = "Operational";
                conservationprio = "ROUTINE";
                rate = 0.00;
            } else if (conditioncode == 'W') {
                condition = "Worn";
                conservationprio = "MEDIUM PRIORITY";
                rate = 0.12;
            } else if (conditioncode == 'C') {
                condition = "Contaminated";
                conservationprio = "HIGH PRIORITY";
                rate = 0.25;
            } else {
                condition = "Unstable";
                conservationprio = "URGENT PRIORITY";
                rate = 0.35;
            }

            int days;
            do {
                System.out.print("Enter Treatment Days: ");
                days = input.nextInt();

                if (days < 0) {
                    System.out.println("Treatment days cannot be negative.");
                }
            } while (days < 0);

            double additionalcharge = treatmentcost * rate;
            double finalcost = treatmentcost + additionalcharge;

            System.out.println("\n========== INSTRUMENT REPORT ==========");
            System.out.println("Instrument ID: " + id);
            System.out.println("Instrument Age: " + age);
            System.out.println("Category: " + category);
            System.out.println("Condition: " + condition);
            System.out.println("Conservation Priority: " + conservationprio);
            System.out.println("Treatment Days: " + days);
            System.out.printf("Base Treatment Cost: %.2f%n", treatmentcost);
            System.out.printf("Additional Charge: %.2f%n", additionalcharge);
            System.out.printf("Final Cost: %.2f%n", finalcost);

            if (condition.equals("Operational") && days <= 5) {
                System.out.println("REDEPLOYMENT APPROVED");
            } else {
                System.out.println("REDEPLOYMENT NOT APPROVED");
            }

            do {
                System.out.print("\nDo you want to continue? (Y/N): ");
                continueChoice = Character.toUpperCase(input.next().charAt(0));

                if (continueChoice != 'Y' && continueChoice != 'N') {
                    System.out.println("Please enter Y or N.");
                }
            } while (continueChoice != 'Y' && continueChoice != 'N');

            input.nextLine(); // Consume newline before the next instrument ID.
        } while (continueChoice == 'Y');

        input.close();
    }
}
