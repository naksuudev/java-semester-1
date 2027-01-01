import java.util.Scanner;

public class Repeatition {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /*// variables declaration
        //automatic loop
        double number = 0, total = 0;
        int counter;

        // counter initialization
        counter = 0;

        while (total < 3) {
            System.out.print("Masukkan nombor : ");
            number = input.nextDouble();

            total = total + number;
            counter = counter + 1;
        }

        // output
        System.out.println("Jumlah          : " + total);*/
        /*
        //non automatic
        //while do while
        double total = 0,number=0;
        char counter;
        
        counter = 'y';

        while (counter=='y') {
            System.out.print("Enter number: ");
            number = input.nextDouble();
            
            total = total + number;

            //counter update
            System.out.print("Enter y to repeat or no : ");
            counter = input.next().charAt(0);
        }

        System.out.println("Total: " + total);
        */
        /*
        double number = 0, total = 0;
        int counter, max;

        System.out.print("Enter maximum loop : ");
        max = input.nextInt();

        // counter initialization
        counter = 0;

        while (counter < max) {
            System.out.print("Masukkan nombor : ");
            number = input.nextDouble();

            total = total + number;
        }
            // counter update
            counter = counter + 1;

            System.out.println("number: " + total);
        }   // while closes here, after the counter update
*/
        //automatic do-while
        
        //automatic loop
  /*      double number = 0, total = 0;
        int counter;

        // counter initialization

        counter = 0;
        do 
        {
            System.out.print("Masukkan nombor : ");
            number = input.nextDouble();

            total = total + number;
            
            counter = counter + 1;
        }
        //counter condition
        while(counter<3);
        System.out.println("total: " + total);*/
        
        //automatic for loop
        double number = 0, total = 0;
        int counter;

        // counter initialization

        for (counter=0;counter < 3; counter = counter + 1) //counter++
        {
            System.out.print("Masukkan nombor : ");
            number = input.nextDouble();

            total = total + number;
        }
        
        System.out.println("total: " + total);
        
        input.close();
        
    }
}