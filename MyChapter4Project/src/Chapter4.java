import java.util.Scanner;

public class Chapter4 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		// INPUT
		double test, project, average;
		String status = "fail",grade = "d",deanlist = "no"; // boleh isytihar begini juga

		System.out.print("Masukkan markah test: ");
		test = input.nextDouble();

		System.out.print("Masukkan markah project: ");
		project = input.nextDouble();

		// PROSES
		average = (test + project) / 2;

		// single selection
		/*if (average >= 50) {
			status = "pass";
		}
		
		if (average < 50) {
			status = "fail";
		}*/
        
		//bil selection
		/*if (average >= 50) {//true body
		    status = "pass";
	        System.out.println("Test: " + test);       
	        System.out.println("Project: " + project); 
	   }
		else {//false body
			status = "fail";
	   }*/
		//multi
		if (average >= 80 && average <= 100)
		{
		    grade = "A";

		    if (average == 100)
		    {
		        deanlist="yes";
		    }
		}
		else if (average >= 70 && average <= 79)
		{
		    grade = "B";
		}
		else if (average >= 60 && average <= 69)
		{
		    grade = "C";
		}
		else
		{
		    grade = "D";
		}

		// OUTPUT
		System.out.println("Average: " + average);
		System.out.println("Grade: " + grade);
		System.out.println("Deanlist:"+ deanlist);

		input.close();
	}
}