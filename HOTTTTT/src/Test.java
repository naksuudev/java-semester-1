import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int validID = 57; // Tukar kepada 2 digit terakhir nombor matrik
        double balanceEWallet = 0;

        while (true) {
            System.out.print("Enter ID number: ");
            int id = input.nextInt();

            if (id != validID) {
                System.out.println("--- Exit the system ---");
                break;
            }

            int topUpAmount;
            do {
                System.out.print("Enter amount to top up [RM100, RM300 or RM500 only]: ");
                topUpAmount = input.nextInt();

                if (topUpAmount != 100 && topUpAmount != 300 && topUpAmount != 500) {
                    System.out.println("Invalid top up amount.");
                }
            } while (topUpAmount != 100 && topUpAmount != 300 && topUpAmount != 500);

            int destination;
            do {
                System.out.print("Enter destination location [1: Indonesia, 2: Singapore]: ");
                destination = input.nextInt();

                if (destination != 1 && destination != 2) {
                    System.out.println("Invalid destination.");
                }
            } while (destination != 1 && destination != 2);

            double parcelWeight;
            do {
                System.out.print("Enter weight in kg: ");
                parcelWeight = input.nextDouble();

                if (parcelWeight <= 0) {
                    System.out.println("Weight must be greater than 0.");
                }
            } while (parcelWeight <= 0);

            String country;
            if (destination == 1) {
                country = "Indonesia";
            } else {
                country = "Singapore";
            }

            String courier = "";
            double normalRate = 0;

            while (normalRate == 0) {
                System.out.print(
                    "Select courier provider [1: Jani, 2: EMS, 3: FeDex, 4: Qexpress, 5: J&T]: "
                );
                int provider = input.nextInt();

                if (destination == 1 && provider == 1) {
                    courier = "Jani";
                    normalRate = 87.50;
                } else if (destination == 1 && provider == 2) {
                    courier = "EMS";
                    normalRate = 121.00;
                } else if (destination == 2 && provider == 3) {
                    courier = "FeDex";
                    normalRate = 34.00;
                } else if (destination == 2 && provider == 4) {
                    courier = "Qexpress";
                    normalRate = 80.00;
                } else if (destination == 2 && provider == 5) {
                    courier = "J&T";
                    normalRate = 52.00;
                } else {
                    System.out.println("Invalid courier for the selected destination.");
                }
            }

            double totalPrice = normalRate * parcelWeight;

            if (topUpAmount == 500 && parcelWeight > 5) {
                // 10% mengikut contoh output PDF.
                // Untuk 0.1% seperti dalam jadual, tukar 0.10 kepada 0.001.
                totalPrice = totalPrice - (totalPrice * 0.10);
            }

            balanceEWallet = balanceEWallet + topUpAmount - totalPrice;

            System.out.println("\nOutput:");
            System.out.printf("Top up amount (RM): %d%n", topUpAmount);
            System.out.println("Destination: " + country);
            System.out.printf("Weight (kg): %.2f%n", parcelWeight);
            System.out.println("Courier: " + courier);
            System.out.printf("Total (RM): %.2f%n", totalPrice);
            System.out.printf("Balance e-wallet (RM): %.2f%n%n", balanceEWallet);
        }

        input.close();
    }
}