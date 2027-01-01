import java.util.*; // import everything for Scanner

public class InputOutput {

    public static void main(String[] args) {
        // declare variables
        String name;
        String studentID;
        int age;
        double weight;
        String hometown;
        char gender;

        Scanner sc = new Scanner(System.in); // create object sc for input

        // input
        System.out.println("Enter Your Name");
        name = sc.nextLine();//read name

        System.out.println("Enter Your Student ID");
        studentID = sc.nextLine();//read id

        System.out.println("Enter Your Age");
        age = sc.nextInt();//read age

        System.out.println("Enter Your Weight (kg)");
        weight = sc.nextDouble();//read weight

        System.out.println("Enter Your Hometown");
        hometown = sc.nextLine();//read hometown
        sc.nextLine();
        
        System.out.println("Enter Your Gender");
        gender = sc.next().charAt(0);//read gender

        // output
        System.out.println("Name     : " + name);
        System.out.println("ID       : " + studentID);
        System.out.println("Age      : " + age);
        System.out.println("Weight   : " + weight + " kg");
        System.out.println("Hometown : " + hometown);
        System.out.println("Gender   : " + gender);
       
        sc.close();

    }
}