import java.util.Scanner;
public class AItech {

	public static char getCourseCode (Scanner input) {
		
		char workcode;
		 System.out.println("Enter workshop code : ");
		 workcode = input.next().charAt(0);
		 return workcode;
	}
	
	public static double calculateSubtotalFee(int  adultPar,int juniorPar,double price) {
		 double TotalAdultFee,TotalJuniorFee,Subtotal;
		
		  TotalAdultFee = adultPar * price;
	      TotalJuniorFee = juniorPar * price;
		  Subtotal = TotalAdultFee + TotalJuniorFee;
		  
		  return Subtotal;
	}
	
	public static double calculateTotalFee(double Subtotal) {
		
		double total,tax,processingFee;
		tax = Subtotal * 0.10;
	    processingFee = 15;
	    total = Subtotal + tax + processingFee;
	    
	    return total;
	}
	
	public static void Display ( String name ,int ic,int adultPar,int juniorPar,char workcode,double Subtotal,double total) {
		
		 System.out.println("--Booking Summary--");
	      System.out.println(" registeration name : "+name );
	      System.out.println("Enter IC / Passport number : "+ ic);
	 	 System.out.println(" number of adult : " +  adultPar);
	 	 System.out.println("Enter workshop code : "+ workcode);
	      System.out.println("number of junior : " + juniorPar);
	      
	      System.out.println("--Booking Summary--");
	      System.out.println("Subtotal : "+ Subtotal);
	      System.out.println("Total Fee : "+ total);
	}
		
	
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
		// TODO Auto-generated method stub
	 String name;
	 int ic,adultPar,juniorPar;
	 char workcode;
	 double price,TotalAdultFee,TotalJuniorFee,Subtotal;
	 double  calculateTotalFee,tax,total,processingFee;
	 
	 //input
	 System.out.println("Enter registeration name : ");
	 name = input.nextLine();
	 
	 System.out.println("Enter IC / Passport number : ");
	 ic = input.nextInt();
	 
	 System.out.println("Enter number of adult : ");
	 adultPar = input.nextInt();
	 
	 System.out.println("Enter number of junior : ");
	 juniorPar = input.nextInt();
	 
	 workcode =getCourseCode(input);
	 
	  if (workcode == 'A') {
          price = 600.00;
      } else if (workcode == 'B') {
          price = 700.00;
      } else if (workcode == 'C') {
          price = 800.00;
      } else if (workcode == 'D') {
          price = 5600.00;
      } else if (workcode == 'E') {
          price = 6000.00;
      } else {
          price = 6200.00; // code F
      }
	  
	  Subtotal=calculateSubtotalFee(adultPar,juniorPar,price);
	  
	  total=calculateTotalFee(Subtotal);
	  
	  Display(name, ic, adultPar, juniorPar, workcode, Subtotal, total);
      
	}

}
