import java.util.Scanner;
public class Shoppingcart {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// TODO Auto-generated method stub
		//input
		int qty;
	    String item;
	    double price;
	    double total;
	    
	    System.out.print("Enter item: ");
	    item = input.nextLine();
	    
	    System.out.print("Enter quantity: ");
	    qty = input.nextInt();
	    
	    System.out.print("Enter price: ");
	    price = input.nextDouble();
	    
	    total = price * qty ;
	    
	    System.out.println("Item: " + item);
	    System.out.println("Quantity : "+ qty);
	    System.out.println("Price : " + price);
	    System.out.println("Total : " + total);

	}

}
