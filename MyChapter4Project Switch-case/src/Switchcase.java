import java.util.Scanner;

public class Switchcase {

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
		
		switch (codetype) {
	    case 'b':
	        price = 2.70;
	        break;
	    case 'c':
	        price = 3.00;
	        break;
	    case 'm':
	        price = 2.30;
	        break;
	    case 'o':
	        price = 2.40;
	        break;
	    default:
	        price = 2.80;
	        break;
	}

		//process
		totalprice = price * quantity;
		
		
		//output
		System.out.print("The price is RM " + totalprice);
		
		input.close();
			

	}

}
