import java.util.Scanner;
public class Elec {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// TODO Auto-generated method stub
		  String househouldname;
		    int householdtype;
		    double usage=0,appliances=0,totalusage=0,usagegap=0;

		    System.out.print("Enter household name: ");
		    househouldname = input.nextLine();
		       
		    System.out.print("Enter household type: ");
		    householdtype = input.nextInt();
		    
		    System.out.print("Enter number of appliances: ");
		    appliances = input.nextInt();

		    for (int i = 1; i <= appliances; i++) {
		        System.out.print("Enter usage for appliance " + i + ": ");
		         usage = input.nextDouble();
		        totalusage += usage;
		    }




		    //calculate total usage
		    usagegap = totalusage - 300;
		    System.out.print("==Usage Summary=="); 
		    System.out.println("Total usage: " + totalusage);
		    System.out.println("Usage gap: " + usagegap);
		    System.out.println("Catagory : " + usage);

		    
		    System.out.println("-- Rebate Status --- ");
		    if (usage <=200 && usagegap <= 50) {
		        System.out.println("Category Low");
		    } else if (usage >= 200  && usage <= 400 && usagegap <= 0) {
		        System.out.println("Category Moderate");
		    } else if (usage > 300 && usagegap > 0) {
		        System.out.println("Category High");
		    }

	}

}
