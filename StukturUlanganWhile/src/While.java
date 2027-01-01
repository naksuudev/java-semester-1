import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double total = 0;
        String counter = "yes";

        while (counter==("yes")) {
            System.out.print("Enter number: ");
            double number = sc.nextDouble();
            sc.nextLine(); // clear leftover newline

            total = total + number;

            System.out.print("Add another counter? (yes/no): ");
            counter = sc.nextLine();
        }

        System.out.println("Total: " + total);
        sc.close();

    }
}