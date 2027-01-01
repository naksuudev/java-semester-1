import java.util.Scanner;

public class Imover {

	public static void main(String[] args) {
		
		   Scanner input = new Scanner(System.in);
		   String again = null;
		   do {

		   int packagee=0;
		   String packagename;
		   
		   System.out.print("Masukkan jenis package (1, 2, atau lainnya): ");
	       packagee = input.nextInt(); 
	        
		  
		   double price;
		   if (packagee == 1) {
	            price = 1600.00;
	            packagename = "Residential/ Commercial Relocation";
	        } else if (packagee == 2) {
	            price = 800.00;
	            packagename = "Disposal/ \r\n"+ "Storage Service ";
	        } else {
	            price = 600.00; 
	            packagename = "Packing/ \r\n" + "Unpacking Service ";
	            
	        }    
		   System.out.print("Quantity for wrapping service: ");
		   int wrapQty = input.nextInt();
		   double wrapCost = wrapQty * 20.00;
		   
		   double lori;
		   
		   
	        } while (again.equals("001"));

		   
	}

}
