import java.util.Scanner;

public class IntroArray {

    public static void displayOutput(int max,String[] studentID, int[] age, char[] gender,
                                     double[] testMark, double[] projectMark, double[] total)                    // int, bukan int[]
    {
        // display array output
        for (int i = 0; i < max; i++)                            // i diisytihar dalam loop
        {
            System.out.println();                                // jarak
            System.out.println("Student " + (i + 1) + ":");
            System.out.println("studentID=" + studentID[i]);
            System.out.println("age=" + age[i]);
            System.out.println("gender=" + gender[i]);
            System.out.println("testMark=" + testMark[i]);
            System.out.println("projectMark=" + projectMark[i]);
            System.out.println("totalMark=" + total[i]);
        }   
        return;
    }                                                            // tutup function
    
    public static int inputAge() {
    	  Scanner input = new Scanner(System.in);
    	  int age;
    	  System.out.print("Age           : ");
          age = input.nextInt();
    	 return age;
    }
    
    public static double calcTotal(double testMark,double projectMark) {
    	 Scanner input = new Scanner(System.in);
    	 double total;
    	 total = testMark+ projectMark;
    	 return total;
    }
    
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i;                                                   // counter
        int max;                                                 // bilangan input pilihan user

        System.out.print("How many people do you want to enter? ");
        max = input.nextInt();

        int[] age = new int[max];
        String[] studentID = new String[max];
        char[] gender = new char[max];
        double[] testMark = new double[max];
        double[] projectMark = new double[max];
        double[] total = new double[max];

        // get input from user
        for (i = 0; i < max; i++)
        {
            System.out.println();
            System.out.print("Student ID    : ");
            studentID[i] = input.next();
            System.out.print("Gender [M/F]  : ");
            gender[i] = input.next().charAt(0);
            System.out.print("Test mark     : ");
            testMark[i] = input.nextDouble();
            System.out.print("Project mark  : ");
            projectMark[i] = input.nextDouble();
            age[i] = inputAge(testMark[i]+ projectMark[i]);//function call
          total[i]= calcTotal();//function call
        }
        
        
     
        
        // panggil function (7 argument, turutan sama dengan parameter)
        displayOutput(max,studentID, age, gender, testMark, projectMark, total);

        input.close();
    }
}