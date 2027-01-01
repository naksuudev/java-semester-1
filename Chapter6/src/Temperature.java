import java.util.Scanner;

public class Temperature {

    public static void main(String[] args) {
        int max, counter;
        double total = 0;
        double avg;

        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan bilangan temperature :");
        max = input.nextInt();

        double[] temperature = new double[max];

        // array input
        for (counter = 0; counter < max; counter++) {
            System.out.print("Enter temperature " + (counter + 1) + ": ");
            temperature[counter] = input.nextDouble();

            total = total + temperature[counter];
           
        }
        avg = total / max;
        input.close();

        // display array output
        for (counter = 0; counter < max; counter++) {
            System.out.println("Temperature " + (counter + 1) + ": " + temperature[counter]);
        }

        System.out.println("Total temperature: " + total);
        System.out.println("Average: " + avg);
        
    }
}