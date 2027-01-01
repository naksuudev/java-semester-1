import java.util.Scanner;
public class CmcBooking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		//declaration
		double rate,discount,finalcost,roomcost,equipmentcost,equipment,subtotal,roomrate;
		int room,hours;
		double microphone,stand,headphone,discountfinal,finalcostusd;
		
		
		 System.out.println("====COMMUNITY MUSIC CENTRE====");
		 System.out.println("1.Band room-RM90 per hour");
		 System.out.println("2.Piano room-Rm40 per hout");
		 System.out.println("3.Recording room -Rm120 per hour");
		System.out.println("Select music practice room(1/2/3)");
		room = input.nextInt();
		
		if (room==1) {
			
			roomrate =  90.00;
		}
		else if (room==2) {
			
			roomrate = 40.00;
			
		}
		else {
		
			roomrate = 120.00;
		}

		System.out.println("Enter number of booking hours :");
		hours = input.nextInt();
		
		System.out.println("====ADDITIONAL EQUIPMENT====");
		System.out.println("Please enter number of required units.Enter 0 if the equipment is not required");
		System.out.println("Microphone : ");
		microphone =input.nextDouble();
		
		if (microphone==1) {
			
			rate = 10.00;
		}
		else  {
			
			rate = 00.00;
		}
		
		System.out.println("Music Stand : ");
		stand = input.nextDouble();
		
		if (stand==1) {
			
			rate =  5.00;
		}
		else  {
			
			rate = 00.00;
		}
		
		System.out.println("Headphone Set : ");
		headphone = input.nextDouble();
		
		if (headphone==1) {
			
			rate =  8.00;
		}
		else  {
			
			rate = 00.00;
		}
		
		
		
		//process
		
        if (hours>= 1 && hours <=2)
        {
           discount = 0.00;
        }
        else if (hours>= 3 && hours <= 5)
        {
        	discount = 0.10;
        }
        else
        {
        	discount = 0.15;
        }
        
        roomcost = roomrate * hours;
        equipmentcost = rate*hours;
        subtotal = roomcost + equipmentcost;
        discountfinal= subtotal * discount;
        finalcost = subtotal -discount;
        finalcostusd = finalcost * 4.50;
        
        
        System.out.println("====BOOKING SUMMARY==");
        System.out.println("Roomcost :"+ roomcost);
        System.out.println("Equipment Cost : " + equipmentcost);
        System.out.println("Subtotal : " + subtotal);
        System.out.println("Discountt : " +discountfinal);
        System.out.println("FInal Cost : " + finalcost);
        System.out.println("Final Cost : " + finalcostusd);
        System.out.println("Thank you for using Community MusicCentre");
        
        
	}

}
