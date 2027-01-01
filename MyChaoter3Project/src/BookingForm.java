import java.util.Scanner;
public class BookingForm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		//INPUT
		System.out.print("Masukkan Booking ID: ");
		String bookingID =  input.nextLine();
		
		System.out.print("Masukkan Qty1: ");
		int qty1 = input.nextInt();
		System.out.print("Masukkan Qty2: ");
	    int qty2 = input.nextInt();
	    System.out.print("Masukkan Qty3: ");
	    int qty3 = input.nextInt();

	    System.out.print("Masukkan Price1: ");
	    double price1 = input.nextDouble();
	    System.out.print("Masukkan Price2: ");
		double price2 = input.nextDouble();
		System.out.print("Masukkan Price3: ");
		double price3 = input.nextDouble();
		
		System.out.print("Masukkan Item1: ");
	    String item1 = input.nextLine();
	    
	    System.out.print("Masukkan Item2: ");
	    String item2 = input.nextLine();
	    
	    System.out.print("Masukkan Item3: ");
		String item3 = input.nextLine();
	    
	    //Proses
		double totalitem1 = price1 * qty1;
		double totalitem2 = price2 * qty2;
		double totalitem3 = price3 * qty3;
		double overallprice = totalitem1 +  totalitem2 + totalitem3;
		
		//OUTPUT PAPAR
		System.out.println("====BUTIRAN TEMPAHAN=====");
		System.out.println("Booking ID :" + bookingID);
		System.out.println("Rm Totalitem1:" + totalitem1);
		System.out.println("Rm Totalitem2:" + totalitem2);
		System.out.println("Rm Totalitem3:" + totalitem3);
		System.out.println("Overall Price:RM" + overallprice);
		
		input.close();

	}

}
