import java.util.Scanner;

public class Waterusage {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double rate, water, consumption = 0, target;
        double basecost, servicecharge, totalbill, consumptionchange;
        double discountRate, discountAmount, finalbill;
        double z;
        int employees = 0, type = 0, x = 0, y = 0;
        char counter = 'y';

        while (counter == 'y') {

            // input
            System.out.print("Enter current water consumption (m³) : ");
            water = input.nextDouble();

            // counter initialization
            x = 0;

            // counter condition
            while (x != 1 && x != 2 && x != 3) {
                System.out.print(
                    "Enter customer type (1 Residential, 2 Commercial, 3 Industrial): "
                );
                type = input.nextInt();
                x = type;
            }

            y = -1;

            while (y < 0) {
                System.out.print("Enter number of occupants/employees : ");
                employees = input.nextInt();
                y = employees;
            }

            z = 1001;

            while (z > 1000) {
                System.out.print("Enter previous month consumption (m³) : ");
                consumption = input.nextDouble();
                z = consumption;
            }

            System.out.print("Enter target consumption (m³) : ");
            target = input.nextDouble();

            // rate by customer type
            if (type == 1) {
                rate = 1.35;
            } else if (type == 2) {
                rate = 2.80;
            } else {
                rate = 3.45;
            }

            // process
            basecost = water * rate;
            servicecharge = employees * 5.00;
            totalbill = basecost + servicecharge;

            if (consumption != 0) {
                consumptionchange = ((water - consumption) / consumption) * 100;
            } else {
                consumptionchange = 0;
            }

            // discount
            if (totalbill >= 500) {
                discountRate = 0.10;
            } else if (totalbill >= 400) {
                discountRate = 0.09;
            } else if (totalbill >= 300) {
                discountRate = 0.05;
            } else {
                discountRate = 0.0;
            }

            discountAmount = totalbill * discountRate;
            finalbill = totalbill - discountAmount;

            // target check
            if (water <= target) {
                System.out.println("Within Conservation Target");
            } else {
                System.out.println("Conservation Target - Reduce Usage!");
            }

            // output
            System.out.printf("Base water cost      : RM %.2f%n", basecost);
            System.out.printf("Service charge       : RM %.2f%n", servicecharge);
            System.out.printf("Total monthly bill   : RM %.2f%n", totalbill);
            System.out.printf("Consumption change   : %.2f%%%n", consumptionchange);
            System.out.printf("Discount amount      : RM %.2f%n", discountAmount);
            System.out.printf("Final bill           : RM %.2f%n", finalbill);

            // continue or exit
            System.out.print("Enter y to continue, n to exit : ");
            counter = Character.toLowerCase(input.next().charAt(0));
        }

        System.out.println("Program ended. Thank you!");
        input.close();
    }
}