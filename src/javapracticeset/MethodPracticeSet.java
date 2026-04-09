package javapracticeset;

public class MethodPracticeSet {

//	static void multiplication(int n)
//	{
//		for(int i=1;i<=10;i++) 
//		{
//		 System.out.format("%d X %d = %d\n",n,i,n*i);
//		}
//	}
	
//	static void pattern1(int n)
//	{
//		for(int i=0;i<n;i++)
//		{
//			for(int j=0;j<i+1;j++)
//			{
//				System.out.print("*");
//			}
//			System.out.println("");
//		}
//	}
	
	/*
	sum(n) = 1 + 2 + 3....+(n-1)+n;
	sum(n) = sum(n-1) + n;
	sum(3) = 3 + sum(2);
	sum(3) = 3 + 2 + sum(1);
	sum(3) = 3 + 2 + 1;
	*/
	
	static int SumRec(int n)
	{
		//Base condition
		if(n==1)
		{
			return 1;
		}
		return n + SumRec(n-1);
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// 1.Table of number
		//multiplication(7);
		
		// 2.Pattern 1
		//pattern1(4);
		
		// 3. Sum of natural numbers
//		int c =SumRec(3);
//		System.out.println(c);
		
	}

}
