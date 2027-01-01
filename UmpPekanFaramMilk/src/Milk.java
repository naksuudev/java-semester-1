import java.util.Scanner;

public class Milk {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double A = 1.15, B = 0.25, price = 4.50;
        double weight, C, m;
        double totalmilk = 0, valuemilk;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter weight " + i + ") - ");   // prompt, nombor i berubah
            weight = input.nextDouble();                       // baca berat

            if (weight < 600)
                C = 0.2;
            else
                C = 0.5;

            m = (A * Math.pow(weight, 0.54) + B) * C;
            totalmilk += m;
        }

        valuemilk = totalmilk * price;

        System.out.printf("Total milk produce in Liter = %.2f%n", totalmilk);
        System.out.printf("Sell value of milk = RM%.2f%n", valuemilk);
        System.out.printf("Sell value of milk = RM%.7f%n ", valuemilk);
    }
}
