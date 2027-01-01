import java.util.Scanner;

public class Coolyummy {

	public static void display() {
		
	    System.out.println("Ala Carte\t\t\t\t\tPrice (RM)");
	    System.out.println("1 scoop\t\t\t\t\t\t6.90+(6.90*0.06)");
	    System.out.println("2 scoop\t\t\t\t\t\t12.00+(12.00*0.06)");
	    System.out.println("3 scoop\t\t\t\t\t\t19.00+(19.00*0.06)");
	    System.out.println("Combo\t\t\t\t\t\tPrice (RM)");
	    System.out.println("2 scoops of ice cream, toppings and 1 waffle\t14.00");

	   
	}
	
	public static int input(Scanner input) {
		   int menu;
	       System.out.print("Enter menu 1: Ala carte, 2-Combo: ");
           menu = input.nextInt();
           return menu;

	}
	
	public static int inputscoop(Scanner input) {
		int scoop;
        System.out.print("Enter scoop: ");
        scoop = input.nextInt();
        return scoop;
	}
	
	
	public static double totalprice(Scanner input,int menu,int scoop) {
	double price;
    if (menu == 1) {
        if (scoop == 1) {
            price = 6.90 + (6.90 * 0.06);
        } else if (scoop == 2) {
            price = 12.00 + (12.00 * 0.06);
        } else if (scoop == 3) {
            price = 19.00 + (19.00 * 0.06);
        } else {
            price = 0.0;
        }
    } else if (menu == 2) {
        price = 14.00;
    } else {
        price = 0.0;
    }

    return price;
    
	}
    
	public static void displayoutput(int menu,int scoop,double price) {
	
    System.out.println("Menu: " + menu);
    System.out.println("Scoop: " + scoop);
    System.out.printf("Total: %.2f%n", price);
	
	}
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int scoop = 0,menu, repeat;
        double price = 0;

        do {
            // 1. Bahagian Papar Menu (Bakal Function 1)
            display();
            // 2. Bahagian Input Menu (Bakal Function 2)
           menu = input(input);
            // 3. Bahagian Input Scoop (Bakal Function 3 jika menu == 1)
            if (menu == 1) {
            	scoop = inputscoop(input);
            } else if (menu == 2) {
                scoop = 2;
            } else {
                scoop = 0;
            }

            // 4. Bahagian Kira Harga (Bakal Function 4)
            price = totalprice(input,menu,scoop);
            // 5. Bahagian Papar Output (Bakal Function 5)
            displayoutput(menu,scoop,price);

            // --- Ulangan Program ---
            System.out.print("Repeat 1, Exit- 0: ");
            repeat = input.nextInt();

        } while (repeat == 1);

        input.close();
    }
}
