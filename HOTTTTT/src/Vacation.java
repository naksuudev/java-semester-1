import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int validID = 57; // Tukar kepada 2 digit terakhir nombor matrik
        double balance = 0;

        while (true) {
            System.out.print("Enter ID number: ");
            int id = input.nextInt();

            if (id != validID) {
                System.out.println("--- Exit the system ---");
                break;
            }

            int topUp;
            do {
                System.out.print("Enter amount to top up [RM100, RM300 or RM500 only]: ");
                topUp = input.nextInt();
            } while (topUp != 100 && topUp != 300 && topUp != 500);

            int destination;
            do {
                System.out.print("Enter destination location [1: Indonesia, 2: Singapore]: ");
                destination = input.nextInt();
            } while (destination != 1 && destination != 2);

            double weight;
            do {
                System.out.print("Enter weight in kg: ");
                weight = input.nextDouble();
            } while (weight <= 0);

            String country;
            String courier = "";
            double rate = 0;

            if (destination == 1) {
                country = "Indonesia";
            } else {
                country = "Singapore";
            }

            while (rate == 0) {
                System.out.print(
                    "Select courier provider [1: Jani, 2: EMS, 3: FeDex, 4: Qexpress, 5: J&T]: "
                );
                int provider = input.nextInt();

                if (destination == 1 && provider == 1) {
                    courier = "Jani";
                    rate = 87.50;
                } else if (destination == 1 && provider == 2) {
                    courier = "EMS";
                    rate = 121.00;
                } else if (destination == 2 && provider == 3) {
                    courier = "FeDex";
                    rate = 34.00;
                } else if (destination == 2 && provider == 4) {
                    courier = "Qexpress";
                    rate = 80.00;
                } else if (destination == 2 && provider == 5) {
                    courier = "J&T";
                    rate = 52.00;
                } else {
                    System.out.println("Invalid courier for this destination.");
                }
            }

            double totalPrice = rate * weight;

            if (topUp == 500 && weight > 5) {
                // 10% mengikut contoh output PDF.
                // Tukar 0.10 kepada 0.001 untuk 0.1% mengikut jadual.
                totalPrice = totalPrice - (totalPrice * 0.10);
            }

            balance = balance + topUp - totalPrice;

            System.out.println("\nOutput:");
            System.out.printf("Top up amount (RM): %d%n", topUp);
            System.out.println("Destination: " + country);
            System.out.printf("Weight (kg): %.2f%n", weight);
            System.out.println("Courier: " + courier);
            System.out.printf("Total (RM): %.2f%n", totalPrice);
            System.out.printf("Balance e-wallet (RM): %.2f%n%n", balance);
        }

        input.close();
    }
}
