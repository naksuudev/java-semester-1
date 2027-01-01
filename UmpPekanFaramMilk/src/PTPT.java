import java.util.Scanner;
public class PTPT {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input= new Scanner(System.in);
		
		//input
		String id,name;
		double salary,deductamount,percent,newsalary,total=0;
		int pilihan=1;
		
		while(pilihan==1) {
		
		
		System.out.print("Enter Employee ID :");
		id = input.nextLine();
		
		System.out.print("Enter Name :");
		name = input.nextLine();
		
		System.out.print("Enter Salary :");
		salary = input.nextDouble();
		

		if(salary<2000)
		{
			percent = 0.00;
		}
		else if (salary >= 2000 && salary < 2500.00)
		{
			percent = 0.02;
		}
		else if (salary >=2500 && salary <3000.00 )
		{
			percent = 0.03;
		}
		else if (salary >=3000 && salary <4000.00 )
		{
			percent = 0.05;
		}
		else if (salary >=4000 && salary <6000.00 )
		{
			percent = 0.08;
		}
		else if (salary >=6000 && salary <8000.00 )
		{
			percent = 0.010;
		}
		else
		{
			percent = 0.015;
		}
		
		//process
		deductamount = salary * percent;
		newsalary = salary - deductamount;
		total += deductamount;
		
		System.out.println("--------------SukaShares-PTPT--------------");
		System.out.printf("Enter Salary :" + salary);
		System.out.println("Employee ID :" + id);
		System.out.println("Name :"+name);
		System.out.println("PTPT Deduct Amount :" + deductamount);
		System.out.printf("New salary :" + newsalary);
		System.out.println("Total :" + total);
		
		
		System.out.println("Do you wish to continue(1=yes/0=no)? :");
		pilihan = Integer.parseInt(input.nextLine());
		}
	}

}