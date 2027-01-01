import java.util.Scanner;

public class RC26131_Vegetable {
	
	public static double subtotalfeee(char code,int strays,int htrays,double price) {
		double hstraysfeee,straysfee,subtotal;
		
	    hstraysfeee = htrays * price;
	    straysfee = strays * (price * 0.75);
	    subtotal = hstraysfeee + straysfee;
		return subtotal;
	}
	
	
	public static double calculateGroupDiscount(int strays,int htrays,double subtotal,double price) {
		double groupdis,discount,straysfee;
		int totaltrays;
		double hstraysfeee;
		
	 	totaltrays = htrays + strays;
	 	
	 	
	    if (totaltrays >= 1 && totaltrays <= 4)
        {
	    	discount = 0.0;
        }
        else if (totaltrays >= 5 && totaltrays <= 9)
        {
        	discount = 0.06;
        }
        else
        {
        	discount = 0.12;
        } 
	    
	
		
		 groupdis = subtotal * discount;
		 return groupdis;
	}
	
	public static double calculateTotalFee(double subtotal,double groupdis) {
		double totalfee;
		double tax=subtotal * 0.06;
		double processingfee = 9;
		 totalfee = (subtotal - groupdis) + tax + processingfee;
		 
		 return totalfee;
	}
	
	
	
	
	
	
	public static void display(String name,int order,int htrays,int strays,char code,double subtotal,double groupdis,double totalfee) {
		
		 System.out.println("====Summary====");
		 System.out.println("Buyer Name :" + name);
		 System.out.println("Order Reference :" + order);
		 System.out.println("Hardened Trays :" + htrays);
		 System.out.println("Stater Trays :" + strays);
		 System.out.println("Seedling code :" + code);
		 System.out.printf("Subtotal: RM %.2f%n", subtotal);
	     System.out.printf("Group discount: RM %.2f%n", groupdis);
	     System.out.printf("Total fee: RM %.2f%n", totalfee);

		
	}
	
	
	public static void thankYouMessage() {
		
		 System.out.println("Thank you for choosing our nursery.");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		String name;
		int order,htrays,strays;
		char code;
		double price,discount,subtotal,sst,groupdis,totalfee,htraysfeee,straysfee ;
		int totaltrays;
		
		//
		 System.out.println("====Vegetable Seedling Order====");
		 System.out.println("Enter Buyer Name :");
		 name = input.nextLine();
		 System.out.println("Enter order refrence :");
		 order = input.nextInt();
		 System.out.println("Enter hardened tray :");
		 htrays = input.nextInt();
		 System.out.println("Enter stater trays :");
		 strays = input.nextInt();
		 System.out.println("Enter seeding code :");
		 code = input.next().charAt(0);
		 
		 	 
		 	if (code == 'A' || code == 'a')
	        {
	            price = 16.00;
	        }
	        else if (code == 'B'  || code == 'b' )
	        {
	            price = 20.00;
	        }
	        else if (code == 'C'  || code == 'c' )
	        {
	            price = 24.00;
	        }
	        else if (code == 'D'  || code == 'd' )
	        {
	            price = 28.00;
	        }
	        else if (code == 'E'  || code == 'e' )
	        {
	            price = 32.00;
	        }
	        else if (code == 'F'  || code == 'f' )
	        {
	            price = 36.00;
	        }
	        else
	        {
	            System.out.println("Invalid vegetable code!");
	            input.close();
	            return;
	        } 
		 	
	
		  
		    //calculation
		 subtotal= subtotalfeee(code,strays,htrays, price);
		
		 groupdis = calculateGroupDiscount(strays, htrays,subtotal,price);
		 
		 totalfee = calculateTotalFee(subtotal,groupdis);
		 
		 display( name, order,htrays,strays, code, subtotal, groupdis, totalfee);
		
		 thankYouMessage();
		
		 
		 
		    
		    

	}

}
