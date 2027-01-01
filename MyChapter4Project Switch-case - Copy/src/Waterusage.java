import java.util.Scanner;

public class Waterusage {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // declaration
        double rate, water, consumption, target;
        double basecost, servicecharge, totalbill, consumptionchange;
        int employees, type;

        // input
        System.out.print("Enter current water consumption (m³) : ");
        water = input.nextDouble();

        System.out.print("Enter customer type 1 for Residential, 2 for Commercial, 3 for Industrial : ");
        type = input.nextInt();

        System.out.print("Enter number of occupants/employees : ");
        employees = input.nextInt();

        System.out.print("Enter previous month consumption (m³) : ");
        consumption = input.nextDouble();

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
        consumptionchange = ((water - consumption) / consumption) * 100; // % change

       //OUTPUT
       System.out.println("Base water cost : RM " + basecost);
       System.out.println("Service charge : RM " + servicecharge);
       System.out.println("Total monthly bill : RM" + totalbill );
       System.out.println("Consumption change : RM" + consumptionchange);
      
       //OUTPUT WITHIN TARGET OR NOT
       if (water <= target) {
    	    System.out.println("Within Conservation Target");
    	} else {
    	    System.out.println("Conservation Target – Reduce Usage!");
    	}
       input.close();       
    }
}