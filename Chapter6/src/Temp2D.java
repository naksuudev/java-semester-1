import java.util.Scanner;

public class Temp2D {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int row, col;
        int maxDay,maxTemp;

        // user masukkan saiz
        System.out.print("Enter number of days : ");//row
         maxDay = input.nextInt();

        System.out.print("Enter number of Temp : ");//column
         maxTemp = input.nextInt();

        // array dibuat selepas tahu saiz
        double[][] temp = new double[maxDay][maxTemp];
        double[] total = new double[maxDay];

        // input
        for (row = 0; row < maxDay; row++)
        {
            System.out.println("Day" + (row + 1));

            for (col = 0; col < maxTemp; col++)
            {
                System.out.print("Enter Temperature " + (col + 1) + ": ");
                temp[row][col] = input.nextDouble();
                total[row] = total[row] + temp[row][col];
            }
        }

        // paparan
        for (row = 0; row < maxDay; row++)
        {
            System.out.println("Day" + (row + 1));

            for (col = 0; col < maxTemp; col++)
            {
                System.out.println("Temperature [" + row + "][" + col + "] = " + temp[row][col]);
            }

         
            System.out.println("Total temperature = " + total[row]);
         
            System.out.println();
        }
    }
}