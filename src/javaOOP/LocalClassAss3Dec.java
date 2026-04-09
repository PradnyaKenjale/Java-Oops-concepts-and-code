package javaOOP;
import java.util.Scanner;
public class LocalClassAss3Dec {
	
	
	class local
	{
		int a,b;
		local(int x, int y)
		{
			a=x;
			b=y;
			int add = a+b;
			System.out.println("Addition "+add);
			System.out.println("Substraction : "+(b-a));
			float div = add/a;
			System.out.println("Division "+div);
			System.out.println("Substraction : "+(a*b));
			
			
			
			
		}//local method
	}//local class
	//System.out.println("Enter Two numbers : ");
	Scanner objScan=new Scanner(System.in);
	int x=objScan.nextInt();
	int y=objScan.nextInt();
	
	local obj = new local(x,y);
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//write local class and perform arithmatic operations


		System.out.println("Enter Two numbers : ");
		
		LocalClassAss3Dec objouter = new LocalClassAss3Dec();
		
		
		
		
		
		

	}//end main

}//end LocalClassAss3Dec
