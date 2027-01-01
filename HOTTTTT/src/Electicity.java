import java.util.Scanner;

public class Electicity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalHouseholds = 0;
        int lowCount = 0;
        int moderateCount = 0;
        int highCount = 0;
        int eligibleCount = 0;
        int partialCount = 0;
        int notEligibleCount = 0;

        char continueChoice;

        System.out.println("====================================");
        System.out.println("     Electricity Usage Evaluation");
        System.out.println("====================================");

        do {
            System.out.println("\nHousehold " + (totalHouseholds + 1));

            System.out.print("Enter name: ");
            String householdName = input.nextLine();

            System.out.println("\nSelect House Type:");
            System.out.println("1. Apartment");
            System.out.println("2. Terrace");
            System.out.println("3. Bungalow");

            int houseType;
            do {
                System.out.print("Enter choice: ");
                houseType = input.nextInt();

                if (houseType < 1 || houseType > 3) {
                    System.out.println("Please enter 1, 2, or 3.");
                }
            } while (houseType < 1 || houseType > 3);

            String houseTypeName;
            if (houseType == 1) {
                houseTypeName = "Apartment";
            } else if (houseType == 2) {
                houseTypeName = "Terrace";
            } else {
                houseTypeName = "Bungalow";
            }

            int numberOfAppliances;
            do {
                System.out.print("\nEnter number of appliances: ");
                numberOfAppliances = input.nextInt();

                if (numberOfAppliances < 0) {
                    System.out.println("The number cannot be negative.");
                }
            } while (numberOfAppliances < 0);

            double totalUsage = 0;

            for (int i = 1; i <= numberOfAppliances; i++) {
                double applianceUsage;

                do {
                    System.out.print(
                        "Enter usage for appliance " + i + " (kWh): "
                    );
                    applianceUsage = input.nextDouble();

                    if (applianceUsage < 0) {
                        System.out.println("Usage cannot be negative.");
                    }
                } while (applianceUsage < 0);

                totalUsage += applianceUsage;
            }

            double usageGap = totalUsage - 300;
            String category;

            // Classify by usage, then apply the required gap condition.

            String recommendation;

            if (category.equals("High")) {
                highCount++;
                recommendation = "Reduce electricity usage immediately.";
            } else if (category.equals("Moderate")) {
                moderateCount++;a
                recommendation = "Monitor usage to avoid increase.";
            } else {
                lowCount++;
                recommendation = "Efficient usage. Maintain current practice.";
            }

            String eligibility;

            if (category.equals("High") || totalUsage > 300) {
                eligibility = "Not Eligible";
                notEligibleCount++;
            } else if (houseType == 1) {
                eligibility = "Eligible for Rebate";
                eligibleCount++;
            } else {
                eligibility = "Partial Rebate";
                partialCount++;
            }

            totalHouseholds++;

            System.out.println("\n--- Usage Summary ---");
            System.out.println("Household Name     : " + householdName);
            System.out.println("House Type         : " + houseTypeName);
            System.out.printf("Total Usage        : %.2f kWh%n", totalUsage);
            System.out.printf("Usage Gap          : %.2f kWh%n", usageGap);

            if (usageGap > 0) {
                System.out.println("Usage Status       : Above recommended usage");
            } else if (usageGap < 0) {
                System.out.println("Usage Status       : Below recommended usage");
            } else {
                System.out.println("Usage Status       : At recommended usage");
            }

            System.out.println("Category           : " + category);

            System.out.println("\n--- Rebate Status ---");
            System.out.println("Eligibility        : " + eligibility);
            System.out.println("\nRecommendation     : " + recommendation);

            do {
                System.out.print("\nDo you want to continue? (Y/N): ");
                continueChoice = Character.toUpperCase(input.next().charAt(0));

                if (continueChoice != 'Y' && continueChoice != 'N') {
                    System.out.println("Please enter Y or N.");
                }
            } while (continueChoice != 'Y' && continueChoice != 'N');

            input.nextLine(); // Consume newline before reading the next name.

        } while (continueChoice == 'Y');

        System.out.println("\n====================================");
        System.out.println("         Program Terminated");
        System.out.println("====================================");

        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total Households: " + totalHouseholds);

        System.out.println("\nUsage Category:");
        System.out.println("Low: " + lowCount);
        System.out.println("Moderate: " + moderateCount);
        System.out.println("High: " + highCount);

        System.out.println("\nRebate Eligibility:");
        System.out.println("Eligible for Rebate: " + eligibleCount);
        System.out.println("Partial Rebate: " + partialCount);
        System.out.println("Not Eligible: " + notEligibleCount);

        input.close();
    }
}