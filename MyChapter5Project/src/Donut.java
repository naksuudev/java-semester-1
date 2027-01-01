import java.util.Scanner;
public class Donut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		//declaration
		char codetype;
	    int quantity;
		double price = 0.00;
		double totalprice;

		System.out.print("Masukkan Code Type(b/c/m/o/t) : ");
	    codetype = input.next().charAt(0);
		 
		System.out.print("Masukkan Quantity : ");
		quantity = input.nextInt();
		
        if (codetype == 'b') {
            price = 2.70;
        } else if (codetype == 'c') {
            price = 3.00;
        } else if (codetype == 'm') {
            price = 2.30;
        } else if (codetype == 'o') {
            price = 2.40;
        } else {
            price = 2.80;
        }

		//process
		totalprice = price * quantity;
		
		
		//output
		System.out.print("The price is RM " + totalprice);
		
		input.close();
			
	}

}
