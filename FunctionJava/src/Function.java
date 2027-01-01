/*
 2 elements of user defined function:
 a) func definition
 b) func call

 4 types of user defined function:
 a) void without parameter
 b) void with parameter
 c) non-void without parameter
 d) non-void with parameter

 steps:
 a) identify statements to be move to a func
 b) create func definition
 c) cut the statements to the func body. replace with func call
 d) determine void/non void: identify if there are statements in main method require
  data from the user defined func, 
  if yes, pass the data using return. main received tru func call.
  if no, remain as void.
    
 e) determine parameter/without parameter: identify if func definition 
 require data from main method, 
 if yes pass data from main to method using parameter
 if no, remains as without parameter
*/

import java.util.Scanner;

public class Function {

	public static void welcome()
	{
		System.out.println("welcome");
		
		return;
	}
	//void func
	public static void display(String status,String grade)
	{
		
		System.out.println("Status= " + status);
		System.out.println("Grade= " + grade);
		
		return;
	}
	
	//non-void function without parameter
	public static int inputAssign()
	{
		int assign;
		Scanner input = new Scanner(System.in);
		System.out.print("Enter assignment mark:");
		assign = input.nextInt();
		return assign;
	}
	
	//non-void function
	public static int calcTotal( int assign,int project)
	{
		int total;
		total = assign + project;
		return total;
	}
	
	public static int inputProject() 
	{
		 int project;
	    Scanner input = new Scanner(System.in);
	    System.out.print("Enter project mark:");
	    project = input.nextInt();
	    return project;
	}
	
	//main function
	public static void main(String[] args) {

		int numTotal, assign, project, total;
		String status, grade;

		Scanner input = new Scanner(System.in);

		welcome();//function call

		System.out.print("Enter number of total student to be calculated:");
		numTotal = input.nextInt();

		for (int index = 0; index < numTotal; index++) {
			
			assign=inputAssign();//function call
			
			project = inputProject();
			/*System.out.print("Enter project mark:");
			project = input.nextInt();*/

			total=calcTotal(assign,project);//func call
			System.out.println("Total= " + total);

			if (total >= 80 && total <= 100) {
				status = "pass";
				grade = "A";
			} else if (total >= 70 && total <= 79) {
				status = "pass";
				grade = "B";
			} else if (total >= 65 && total <= 69) {
				status = "pass";
				grade = "C";
			} else {
				status = "fail";
				grade = "D";
			}

		display(status,grade);//function call
		//
		}
		System.out.println("End of program");
	}
}